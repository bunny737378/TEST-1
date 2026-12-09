package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f7a implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ lib t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ lib w;
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ lib z;

    public /* synthetic */ f7a(lib libVar, int i, int i2, lib libVar2, int i3, int i4, lib libVar3, int i5, int i6) {
        this.t = libVar;
        this.u = i;
        this.v = i2;
        this.w = libVar2;
        this.x = i3;
        this.y = i4;
        this.z = libVar3;
        this.A = i5;
        this.B = i6;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.B;
        int i2 = this.A;
        lib libVar = this.z;
        int i3 = this.y;
        int i4 = this.x;
        lib libVar2 = this.w;
        int i5 = this.v;
        int i6 = this.u;
        lib libVar3 = this.t;
        kib kibVar = (kib) obj;
        switch (b) {
            case 0:
                if (libVar3 != null) {
                    kib.m(kibVar, libVar3, (i2 - libVar3.q) / 2, (i - libVar3.t) / 2);
                }
                kib.m(kibVar, libVar2, i6, i5);
                kib.m(kibVar, libVar, i4, i3);
                break;
            default:
                kib.m(kibVar, libVar3, i6, i5);
                kib.m(kibVar, libVar2, i4, i3);
                kib.m(kibVar, libVar, i2, i);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ f7a(lib libVar, lib libVar2, int i, int i2, lib libVar3, int i3, int i4, int i5, int i6) {
        this.t = libVar;
        this.w = libVar2;
        this.u = i;
        this.v = i2;
        this.z = libVar3;
        this.x = i3;
        this.y = i4;
        this.A = i5;
        this.B = i6;
    }
}
