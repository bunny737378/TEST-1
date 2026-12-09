package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class b8k implements d8k {
    public final String a;
    public final String b;
    public final Bitmap c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;

    public b8k(String str, String str2, Bitmap bitmap, String str3, String str4, String str5, boolean z, String str6) {
        bjb.z(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = bitmap;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
        this.h = str6;
    }

    @Override // defpackage.d8k
    public final long getId() {
        return ("movie|" + this.a).hashCode();
    }
}
