package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ct3 extends v3a implements fd7 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ct3(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.z = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        return get();
    }

    @Override // defpackage.hx1
    public final xc7 c() {
        r1d.a.getClass();
        return this;
    }

    @Override // defpackage.fd7
    public final Object get() {
        switch (this.z) {
            case 0:
                return ((ry6) this.t).b;
            case 1:
                return ((ry6) this.t).b;
            case 2:
                return ((ry6) this.t).d;
            case 3:
                return ((ty6) this.t).a;
            case 4:
                return ((ty6) this.t).b;
            case 5:
                return ((ty6) this.t).d;
            case 6:
                return ((ry6) this.t).a.b;
            case 7:
                return ((vy6) this.t).b;
            case 8:
                return ((vy6) this.t).c;
            case 9:
                return ((vy6) this.t).d;
            case 10:
                return ((ty6) this.t).e;
            case 11:
                return Boolean.valueOf(((inb) this.t).e);
            default:
                return ((e4a) this.t).getValue();
        }
    }
}
