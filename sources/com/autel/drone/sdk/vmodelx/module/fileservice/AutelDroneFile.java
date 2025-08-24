package com.autel.drone.sdk.vmodelx.module.fileservice;

import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/AutelDroneFile.class */
public class AutelDroneFile {
    private String operation;
    private String object;
    private Integer result;
    private String message;
    private List<ListDTO> list;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/AutelDroneFile$ListDTO.class */
    public static class ListDTO {
        private String name;
        private Integer type;
        private String size;
        private String mtime;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public Integer getType() {
            return this.type;
        }

        public void setType(Integer num) {
            this.type = num;
        }

        public String getSize() {
            return this.size;
        }

        public void setSize(String str) {
            this.size = str;
        }

        public String getMtime() {
            return this.mtime;
        }

        public void setMtime(String str) {
            this.mtime = str;
        }
    }

    public String getOperation() {
        return this.operation;
    }

    public void setOperation(String str) {
        this.operation = str;
    }

    public String getObject() {
        return this.object;
    }

    public void setObject(String str) {
        this.object = str;
    }

    public Integer getResult() {
        return this.result;
    }

    public void setResult(Integer num) {
        this.result = num;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public List<ListDTO> getList() {
        return this.list;
    }

    public void setList(List<ListDTO> list) {
        this.list = list;
    }
}
