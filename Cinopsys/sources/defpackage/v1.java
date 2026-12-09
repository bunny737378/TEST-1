package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class v1 implements jp6, c3d {
    public String q;

    public v1(String str) {
        str.getClass();
        this.q = str;
    }

    public final String a() {
        return this.q;
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        int i = y9l.k;
        x9l x9lVar = new x9l((jyg) obj2);
        bal balVar = (bal) ((cal) obj).u();
        String str = this.q;
        Parcel parcelG = balVar.g();
        stk.c(parcelG, x9lVar);
        parcelG.writeString(str);
        balVar.H(parcelG, 5);
    }

    public final String b() {
        return this.q;
    }

    @Override // defpackage.jp6
    public final void c(hp6 hp6Var) {
        hp6Var.b.v(this.q);
    }

    public /* synthetic */ v1(String str, boolean z) {
        this.q = str;
    }
}
