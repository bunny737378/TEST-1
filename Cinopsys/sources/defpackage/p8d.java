package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class p8d extends qf7 implements ut5 {
    public static final p8d u;
    public static final p8d v;
    public static final p8d w;
    public final /* synthetic */ byte t;

    static {
        int i = 2;
        u = new p8d(i, (byte) 0);
        v = new p8d(i, (byte) 1);
        w = new p8d(i, (byte) 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p8d(int i, byte b) {
        super(i);
        this.t = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z = false;
        switch (this.t) {
            case 0:
                b1d b1dVar = (b1d) obj;
                b1d b1dVar2 = (b1d) obj2;
                b1dVar.getClass();
                b1dVar2.getClass();
                return Boolean.valueOf(b1dVar.a(b1dVar2.d()));
            case 1:
                b1d b1dVar3 = (b1d) obj;
                b1d b1dVar4 = (b1d) obj2;
                b1dVar3.getClass();
                b1dVar4.getClass();
                float f = b1dVar3.b;
                float f2 = b1dVar3.d;
                float fG = rma.g(b1dVar4.d());
                if (fG >= f && fG < f2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                b1d b1dVar5 = (b1d) obj;
                b1d b1dVar6 = (b1d) obj2;
                b1dVar5.getClass();
                b1dVar6.getClass();
                float f3 = b1dVar5.a;
                float f4 = b1dVar5.c;
                float f5 = rma.f(b1dVar6.d());
                if (f5 >= f3 && f5 < f4) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
