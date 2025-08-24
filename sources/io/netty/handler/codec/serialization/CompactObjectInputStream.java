package io.netty.handler.codec.serialization;

import com.autel.base.proguard.m;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.StreamCorruptedException;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/serialization/CompactObjectInputStream.class */
class CompactObjectInputStream extends ObjectInputStream {
    private final ClassResolver classResolver;

    public CompactObjectInputStream(InputStream inputStream, ClassResolver classResolver) {
        super(inputStream);
        this.classResolver = classResolver;
    }

    @Override // java.io.ObjectInputStream
    public void readStreamHeader() throws StreamCorruptedException {
        int i = readByte() & 255;
        if (i != 5) {
            throw new StreamCorruptedException(m.a("Unsupported version: ", i));
        }
    }

    @Override // java.io.ObjectInputStream
    public ObjectStreamClass readClassDescriptor() throws IOException {
        int i = read();
        if (i < 0) {
            throw new EOFException();
        }
        if (i == 0) {
            return super.readClassDescriptor();
        }
        if (i != 1) {
            throw new StreamCorruptedException(m.a("Unexpected class descriptor type: ", i));
        }
        return ObjectStreamClass.lookupAny(this.classResolver.resolve(readUTF()));
    }

    @Override // java.io.ObjectInputStream
    public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
        Class<?> clsResolveClass;
        try {
            clsResolveClass = this.classResolver.resolve(objectStreamClass.getName());
        } catch (ClassNotFoundException unused) {
            clsResolveClass = super.resolveClass(objectStreamClass);
        }
        return clsResolveClass;
    }
}
