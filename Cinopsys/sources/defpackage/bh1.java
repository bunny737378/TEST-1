package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class bh1 {
    public final String a;

    public bh1(String str) {
        this.a = new JSONObject(str).optString("countryCode");
    }

    public bh1(String str, int i) {
        this.a = str;
    }
}
