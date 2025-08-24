package com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota;

import com.autel.base.proguard.p0;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ResultBean;
import java.io.Serializable;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean.class */
public class CheckResponseBean extends ResultBean {
    private Data data;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean$Data.class */
    public static class Data implements Serializable {
        private boolean need_upgrade;
        private String pkg_url = "";
        private UpgradeTask upgrade_task;
        private ProductPkg product_pkg;
        private Product product;

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean$Data$Product.class */
        public static class Product implements Serializable {
            private int model_id;
            private String model = "";
            private String img_url = "";
            private String remind_zh = "1. 请确保飞机与遥控器的电量保持在25%以上；\n2. 升级过程请勿关闭飞机，并保持飞机与遥控器处于连接状态；";
            private String remind_en = "1. Please ensure that the power of the aircraft and the remote control is kept above 25%;\n2. Do not turn off the aircraft during the upgrade process, and keep the aircraft connected to the remote control;";
            private String remind_ru = "1. Аптымізаваць алгарытм распазнання выявы.\n2. Аптымізуйце алгарытм перадачы выявы, каб павялічыць адлегласць перадачы выявы.";
            private String remind_uk = "1. Оптимізувати алгоритм розпізнавання зображень.\n2. Оптимізуйте алгоритм передачі зображення, щоб збільшити відстань передачі зображення.";
            private String remind_de = "1. Optimieren Sie den Bilderkennungsalgorithmus.\n2. Optimieren Sie den Bildübertragungsalgorithmus, um die Bildübertragungsdistanz zu erhöhen.";

            public String toString() {
                return p0.a("Product{model_id=").append(this.model_id).append(", img_url='").append(this.img_url).append('\'').append(", remind_zh='").append(this.remind_zh).append('\'').append(", remind_en='").append(this.remind_en).append('\'').append(", remind_ru='").append(this.remind_ru).append('\'').append(", remind_uk='").append(this.remind_uk).append('\'').append(", remind_de='").append(this.remind_de).append('\'').append('}').toString();
            }

            public int getModel_id() {
                return this.model_id;
            }

            public void setModel_id(int i) {
                this.model_id = i;
            }

            public String getImg_url() {
                return this.img_url;
            }

            public void setImg_url(String str) {
                this.img_url = str;
            }

            public String getRemind_zh() {
                return this.remind_zh;
            }

            public void setRemind_zh(String str) {
                this.remind_zh = str;
            }

            public String getRemind_en() {
                return this.remind_en;
            }

            public void setRemind_en(String str) {
                this.remind_en = str;
            }

            public String getRemind_ru() {
                return this.remind_ru;
            }

            public void setRemind_ru(String str) {
                this.remind_ru = str;
            }

            public String getRemind_uk() {
                return this.remind_uk;
            }

            public void setRemind_uk(String str) {
                this.remind_uk = str;
            }

            public String getRemind_de() {
                return this.remind_de;
            }

            public void setRemind_de(String str) {
                this.remind_de = str;
            }

            public String getModel() {
                return this.model;
            }

            public void setModel(String str) {
                this.model = str;
            }
        }

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean$Data$ProductPkg.class */
        public static class ProductPkg implements Serializable {
            private int id;
            private int cost_min;
            private String name = "";
            private String name_en = "";
            private String name_ru = "";
            private String name_uk = "";
            private String name_de = "";
            private String file_name = "";
            private String ver = "";
            private String size = "";
            private String desc_zh = "";
            private String desc_en = "";
            private String desc_ru = "";
            private String desc_uk = "";
            private String desc_de = "";
            private String md5 = "";

            public int getId() {
                return this.id;
            }

            public void setId(int i) {
                this.id = i;
            }

            public String getName() {
                return this.name;
            }

            public void setName(String str) {
                this.name = str;
            }

            public String getName_en() {
                return this.name_en;
            }

            public void setName_en(String str) {
                this.name_en = str;
            }

            public String getName_ru() {
                return this.name_ru;
            }

            public void setName_ru(String str) {
                this.name_ru = str;
            }

            public String getName_uk() {
                return this.name_uk;
            }

            public void setName_uk(String str) {
                this.name_uk = str;
            }

            public String getName_de() {
                return this.name_de;
            }

            public void setName_de(String str) {
                this.name_de = str;
            }

            public String getFile_name() {
                return this.file_name;
            }

            public void setFile_name(String str) {
                this.file_name = str;
            }

            public String getVer() {
                return this.ver;
            }

            public void setVer(String str) {
                this.ver = str;
            }

            public String getSize() {
                return this.size;
            }

            public void setSize(String str) {
                this.size = str;
            }

            public int getCost_min() {
                return this.cost_min;
            }

            public void setCost_min(int i) {
                this.cost_min = i;
            }

            public String getDesc_zh() {
                return this.desc_zh;
            }

            public void setDesc_zh(String str) {
                this.desc_zh = str;
            }

            public String getDesc_en() {
                return this.desc_en;
            }

            public void setDesc_en(String str) {
                this.desc_en = str;
            }

            public String getDesc_ru() {
                return this.desc_ru;
            }

            public void setDesc_ru(String str) {
                this.desc_ru = str;
            }

            public String getDesc_uk() {
                return this.desc_uk;
            }

            public void setDesc_uk(String str) {
                this.desc_uk = str;
            }

            public String getDesc_de() {
                return this.desc_de;
            }

            public void setDesc_de(String str) {
                this.desc_de = str;
            }

            public String getMd5() {
                return this.md5;
            }

            public void setMd5(String str) {
                this.md5 = str;
            }
        }

        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckResponseBean$Data$UpgradeTask.class */
        public static class UpgradeTask implements Serializable {
            private int id;
            private String name = "";
            private String interact_way = "";
            private String upgrade_way = "";
            private String upgrade_type = "";

            public int getId() {
                return this.id;
            }

            public void setId(int i) {
                this.id = i;
            }

            public String getName() {
                return this.name;
            }

            public void setName(String str) {
                this.name = str;
            }

            public String getInteract_way() {
                return this.interact_way;
            }

            public void setInteract_way(String str) {
                this.interact_way = str;
            }

            public String getUpgrade_way() {
                return this.upgrade_way;
            }

            public void setUpgrade_way(String str) {
                this.upgrade_way = str;
            }

            public String getUpgrade_type() {
                return this.upgrade_type;
            }

            public void setUpgrade_type(String str) {
                this.upgrade_type = str;
            }
        }

        public boolean isNeed_upgrade() {
            return this.need_upgrade;
        }

        public void setNeed_upgrade(boolean z) {
            this.need_upgrade = z;
        }

        public String getPkg_url() {
            return this.pkg_url;
        }

        public void setPkg_url(String str) {
            this.pkg_url = str;
        }

        public UpgradeTask getUpgrade_task() {
            return this.upgrade_task;
        }

        public void setUpgrade_task(UpgradeTask upgradeTask) {
            this.upgrade_task = upgradeTask;
        }

        public ProductPkg getProduct_pkg() {
            return this.product_pkg;
        }

        public void setProduct_pkg(ProductPkg productPkg) {
            this.product_pkg = productPkg;
        }

        public Product getProduct() {
            return this.product;
        }

        public void setProduct(Product product) {
            this.product = product;
        }
    }

    public Data getData() {
        return this.data;
    }

    public void setData(Data data) {
        this.data = data;
    }
}
