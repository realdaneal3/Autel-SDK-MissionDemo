package io.netty.buffer;

import io.netty.util.internal.StringUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: expose-release.aar:classes.jar:io/netty/buffer/PoolChunkList.class */
final class PoolChunkList<T> implements PoolChunkListMetric {
    private final PoolArena<T> arena;
    private final PoolChunkList<T> nextList;
    private final int minUsage;
    private final int maxUsage;
    private final int maxCapacity;
    private PoolChunk<T> head;
    private PoolChunkList<T> prevList;
    public static final /* synthetic */ boolean $assertionsDisabled = !PoolChunkList.class.desiredAssertionStatus();
    private static final Iterator<PoolChunkMetric> EMPTY_METRICS = Collections.emptyList().iterator();

    public PoolChunkList(PoolArena<T> poolArena, PoolChunkList<T> poolChunkList, int i, int i2, int i3) {
        if (!$assertionsDisabled && i > i2) {
            throw new AssertionError();
        }
        this.arena = poolArena;
        this.nextList = poolChunkList;
        this.minUsage = i;
        this.maxUsage = i2;
        this.maxCapacity = calculateMaxCapacity(i, i3);
    }

    private static int calculateMaxCapacity(int i, int i2) {
        int iMinUsage0 = minUsage0(i);
        if (iMinUsage0 == 100) {
            return 0;
        }
        return (int) (((100 - iMinUsage0) * i2) / 100);
    }

    private boolean move(PoolChunk<T> poolChunk) {
        if (!$assertionsDisabled && poolChunk.usage() >= this.maxUsage) {
            throw new AssertionError();
        }
        if (poolChunk.usage() < this.minUsage) {
            return move0(poolChunk);
        }
        add0(poolChunk);
        return true;
    }

    private boolean move0(PoolChunk<T> poolChunk) {
        PoolChunkList<T> poolChunkList = this.prevList;
        if (poolChunkList != null) {
            return poolChunkList.move(poolChunk);
        }
        if ($assertionsDisabled || poolChunk.usage() == 0) {
            return false;
        }
        throw new AssertionError();
    }

    private void remove(PoolChunk<T> poolChunk) {
        if (poolChunk == this.head) {
            PoolChunk<T> poolChunk2 = poolChunk.next;
            this.head = poolChunk2;
            if (poolChunk2 != null) {
                poolChunk2.prev = null;
                return;
            }
            return;
        }
        PoolChunk<T> poolChunk3 = poolChunk.next;
        PoolChunk<T> poolChunk4 = poolChunk.prev;
        poolChunk4.next = poolChunk3;
        if (poolChunk3 != null) {
            poolChunk3.prev = poolChunk4;
        }
    }

    private static int minUsage0(int i) {
        return Math.max(1, i);
    }

    public void prevList(PoolChunkList<T> poolChunkList) {
        if (!$assertionsDisabled && this.prevList != null) {
            throw new AssertionError();
        }
        this.prevList = poolChunkList;
    }

    public boolean allocate(PooledByteBuf<T> pooledByteBuf, int i, int i2) {
        if (i2 > this.maxCapacity) {
            return false;
        }
        PoolChunk<T> poolChunk = this.head;
        while (true) {
            PoolChunk<T> poolChunk2 = poolChunk;
            if (poolChunk2 == null) {
                return false;
            }
            if (poolChunk2.allocate(pooledByteBuf, i, i2)) {
                if (poolChunk2.usage() < this.maxUsage) {
                    return true;
                }
                remove(poolChunk2);
                this.nextList.add(poolChunk2);
                return true;
            }
            poolChunk = poolChunk2.next;
        }
    }

    public boolean free(PoolChunk<T> poolChunk, long j, ByteBuffer byteBuffer) {
        poolChunk.free(j, byteBuffer);
        if (poolChunk.usage() >= this.minUsage) {
            return true;
        }
        remove(poolChunk);
        return move0(poolChunk);
    }

    public void add(PoolChunk<T> poolChunk) {
        if (poolChunk.usage() >= this.maxUsage) {
            this.nextList.add(poolChunk);
        } else {
            add0(poolChunk);
        }
    }

    public void add0(PoolChunk<T> poolChunk) {
        poolChunk.parent = this;
        PoolChunk<T> poolChunk2 = this.head;
        if (poolChunk2 == null) {
            this.head = poolChunk;
            poolChunk.prev = null;
            poolChunk.next = null;
        } else {
            poolChunk.prev = null;
            poolChunk.next = poolChunk2;
            poolChunk2.prev = poolChunk;
            this.head = poolChunk;
        }
    }

    @Override // io.netty.buffer.PoolChunkListMetric
    public int minUsage() {
        return minUsage0(this.minUsage);
    }

    @Override // io.netty.buffer.PoolChunkListMetric
    public int maxUsage() {
        return Math.min(this.maxUsage, 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Iterable
    public Iterator<PoolChunkMetric> iterator() {
        PoolChunk<T> poolChunk;
        synchronized (this.arena) {
            if (this.head == null) {
                return EMPTY_METRICS;
            }
            ArrayList arrayList = new ArrayList();
            PoolChunk<T> poolChunk2 = this.head;
            do {
                PoolChunk<T> poolChunk3 = poolChunk2;
                arrayList.add(poolChunk2);
                poolChunk = poolChunk3.next;
                poolChunk2 = poolChunk;
            } while (poolChunk != null);
            return arrayList.iterator();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.arena) {
            PoolChunk<T> poolChunk = this.head;
            PoolChunk<T> poolChunk2 = poolChunk;
            if (poolChunk == null) {
                return "none";
            }
            while (true) {
                PoolChunk<T> poolChunk3 = poolChunk2;
                sb.append(poolChunk2);
                PoolChunk<T> poolChunk4 = poolChunk3.next;
                poolChunk2 = poolChunk4;
                if (poolChunk4 == null) {
                    return sb.toString();
                }
                sb.append(StringUtil.NEWLINE);
            }
        }
    }

    public void destroy(PoolArena<T> poolArena) {
        PoolChunk<T> poolChunk = this.head;
        while (true) {
            PoolChunk<T> poolChunk2 = poolChunk;
            if (poolChunk2 == null) {
                this.head = null;
                return;
            } else {
                poolArena.destroyChunk(poolChunk2);
                poolChunk = poolChunk2.next;
            }
        }
    }
}
