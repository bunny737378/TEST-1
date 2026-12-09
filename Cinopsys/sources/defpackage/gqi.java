package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gqi extends u0 {
    public final nfc a;
    public final boolean b;
    public final byte c;
    public final String d;
    public final Integer e;
    public final wma f;
    public final byte g;

    /* JADX WARN: Multi-variable type inference failed */
    public gqi(nfc nfcVar, int i, int i2, wma wmaVar, int i3) {
        byte b;
        String str = nfcVar.t;
        Integer num = (i3 & 16) != 0 ? null : 0;
        wmaVar = (i3 & 32) != 0 ? null : wmaVar;
        str.getClass();
        this.a = nfcVar;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = num;
        this.f = wmaVar;
        if (i2 < 10) {
            b = 1;
        } else if (i2 < 100) {
            b = 2;
        } else {
            if (i2 >= 1000) {
                ds.i(tb2.k(i2, "Max value ", " is too large"));
                throw null;
            }
            b = 3;
        }
        this.g = b;
    }

    @Override // defpackage.u0
    public final nfc a() {
        return this.a;
    }

    @Override // defpackage.u0
    public final Object b() {
        return this.e;
    }

    @Override // defpackage.u0
    public final String c() {
        return this.d;
    }

    @Override // defpackage.u0
    public final wma d() {
        return this.f;
    }
}
