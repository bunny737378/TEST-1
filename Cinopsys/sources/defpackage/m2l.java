package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class m2l {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final Bundle e;

    public m2l(long j, long j2, Bundle bundle, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.e = bundle;
        this.c = j;
        this.d = j2;
    }

    public static m2l a(itk itkVar) {
        String str = itkVar.q;
        String str2 = itkVar.u;
        return new m2l(itkVar.v, itkVar.w, itkVar.t.i(), str, str2);
    }

    public final itk b() {
        wsk wskVar = new wsk(new Bundle(this.e));
        return new itk(this.a, wskVar, this.b, this.c, this.d);
    }

    public final String toString() {
        String string = this.e.toString();
        String str = this.b;
        int length = String.valueOf(str).length();
        String str2 = this.a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        tb2.A(sb, "origin=", str, ",name=", str2);
        return tb2.q(sb, ",params=", string);
    }
}
