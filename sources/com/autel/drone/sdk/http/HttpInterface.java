package com.autel.drone.sdk.http;

import java.io.File;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/HttpInterface.class */
public interface HttpInterface {
    <T> void head(String str, Headers headers, ResponseCallBack<T> responseCallBack);

    <T> void get(String str, Headers headers, ResponseCallBack<T> responseCallBack);

    <T> BaseRequest get(String str, Headers headers, String str2, ProgressCallBack<T> progressCallBack);

    <T> void get(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack);

    <T> void post(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack);

    <T> void post(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack);

    <T> void post(String str, Headers headers, String str2, File file, ResponseCallBack<T> responseCallBack);

    <T> void post(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack);

    <T> void post(String str, Headers headers, Mutlipart mutlipart, ResponseCallBack<T> responseCallBack);

    <T> void put(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack);

    <T> void put(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack);

    <T> void put(String str, Headers headers, String str2, File file, ResponseCallBack<T> responseCallBack);

    <T> void put(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack);

    <T> void put(String str, Headers headers, Mutlipart mutlipart, ResponseCallBack<T> responseCallBack);

    <T> void delete(String str, Headers headers, ResponseCallBack<T> responseCallBack);

    <T> void delete(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack);

    <T> void delete(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack);

    <T> void delete(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack);

    void download(String str, String str2, ResponseCallBack<File> responseCallBack);

    void download(String str, String str2, FormParams formParams, ResponseCallBack<File> responseCallBack);

    void download(String str, String str2, boolean z, ResponseCallBack<File> responseCallBack);

    void download(String str, String str2, FormParams formParams, boolean z, ResponseCallBack<File> responseCallBack);

    Object postNotCallback(String str, Headers headers, FormParams formParams);

    Object postNotCallback(String str, Headers headers, Mutlipart mutlipart);

    void downloadFile(String str, Headers headers, FormParams formParams, File file);

    OKCancelable downloadCancelable(String str, String str2, ResponseCallBack<File> responseCallBack);

    OKCancelable downloadCancelable(String str, String str2, FormParams formParams, ResponseCallBack<File> responseCallBack);

    OKCancelable downloadCancelable(String str, String str2, boolean z, ResponseCallBack<File> responseCallBack);

    OKCancelable downloadCancelable(String str, String str2, FormParams formParams, boolean z, ResponseCallBack<File> responseCallBack);

    <T> OKCancelable uploadCancelable(String str, Headers headers, FormParams formParams, ResponseCallBack<T> responseCallBack);

    <T> OKCancelable uploadCancelable(String str, Headers headers, String str2, String str3, ResponseCallBack<T> responseCallBack);

    <T> OKCancelable uploadCancelable(String str, Headers headers, String str2, File file, ResponseCallBack<T> responseCallBack);

    <T> OKCancelable uploadCancelable(String str, Headers headers, String str2, byte[] bArr, ResponseCallBack<T> responseCallBack);

    <T> OKCancelable uploadCancelable(String str, Headers headers, Mutlipart mutlipart, ResponseCallBack<T> responseCallBack);
}
