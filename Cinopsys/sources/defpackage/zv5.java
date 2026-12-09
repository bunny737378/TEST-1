package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zv5 extends u0 {
    public final nfc a;
    public final String b;
    public final Object c;

    public zv5(nfc nfcVar, fv3 fv3Var, int i) {
        String str = nfcVar.t;
        fv3Var = (i & 4) != 0 ? null : fv3Var;
        str.getClass();
        this.a = nfcVar;
        this.b = str;
        this.c = fv3Var;
    }

    @Override // defpackage.u0
    public final nfc a() {
        return this.a;
    }

    @Override // defpackage.u0
    public final Object b() {
        return this.c;
    }

    @Override // defpackage.u0
    public final String c() {
        return this.b;
    }
}
