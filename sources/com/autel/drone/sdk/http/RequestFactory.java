package com.autel.drone.sdk.http;

import android.util.Log;
import java.io.File;
import java.io.InputStream;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/RequestFactory.class */
public class RequestFactory {
    private static final String TAG = "RequestFactory";

    public static okhttp3.Headers generateHeaders(Headers headers) {
        return okhttp3.Headers.of(headers.Headers());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> RequestBody generateRequestBody(String str, T t) {
        FormBody formBodyCreate = null;
        if (t == 0) {
            throw new IllegalArgumentException("body can not be null");
        }
        if (t instanceof FormParams) {
            FormParams formParams = (FormParams) t;
            FormBody.Builder builder = new FormBody.Builder();
            if (!formParams.Forms().isEmpty()) {
                for (String str2 : formParams.Forms().keySet()) {
                    builder.add(str2, formParams.Forms().get(str2));
                }
            }
            formBodyCreate = builder.build();
        } else {
            if (str == null) {
                throw new IllegalArgumentException("postmediaType can not be null");
            }
            MediaType mediaType = MediaType.parse(str);
            if (t instanceof String) {
                Log.d(TAG, "--------string-------" + t);
                formBodyCreate = RequestBody.create(mediaType, (String) t);
            } else if (t instanceof File) {
                Log.d(TAG, "--------File-------");
                formBodyCreate = RequestBody.create(mediaType, (File) t);
            } else if (t instanceof byte[]) {
                Log.d(TAG, "--------byte-------");
                formBodyCreate = RequestBody.create(mediaType, (byte[]) t);
            } else if (t instanceof InputStream) {
                Log.d(TAG, "--------inputstream-------");
                formBodyCreate = InputStreamRequestBody.create(mediaType, (InputStream) t);
            }
        }
        return formBodyCreate;
    }
}
