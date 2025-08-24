package com.autel.drone.sdk.vmodelx.module.log;

import java.io.Serializable;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogPrepareResponseBean.class */
public class LogPrepareResponseBean implements Serializable {
    private int retcode;
    private String retmsg;
    private ResultBean result;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogPrepareResponseBean$ResultBean.class */
    public static class ResultBean {
        private int expires;
        private String upload_id;
        private List<UploadUrlsBean> upload_urls;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogPrepareResponseBean$ResultBean$UploadUrlsBean.class */
        public static class UploadUrlsBean {
            private int part_no;
            private String url;

            public int getPart_no() {
                return this.part_no;
            }

            public void setPart_no(int i) {
                this.part_no = i;
            }

            public String getUrl() {
                return this.url;
            }

            public void setUrl(String str) {
                this.url = str;
            }
        }

        public int getExpires() {
            return this.expires;
        }

        public void setExpires(int i) {
            this.expires = i;
        }

        public String getUpload_id() {
            return this.upload_id;
        }

        public void setUpload_id(String str) {
            this.upload_id = str;
        }

        public List<UploadUrlsBean> getUpload_urls() {
            return this.upload_urls;
        }

        public void setUpload_urls(List<UploadUrlsBean> list) {
            this.upload_urls = list;
        }
    }

    public int getRetcode() {
        return this.retcode;
    }

    public void setRetcode(int i) {
        this.retcode = i;
    }

    public String getRetmsg() {
        return this.retmsg;
    }

    public void setRetmsg(String str) {
        this.retmsg = str;
    }

    public ResultBean getResult() {
        return this.result;
    }

    public void setResult(ResultBean resultBean) {
        this.result = resultBean;
    }
}
