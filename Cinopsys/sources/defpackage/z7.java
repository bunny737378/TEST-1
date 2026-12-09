package defpackage;

import androidx.glance.session.SessionWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class z7 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
        this.x = obj2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                return ((z7) t(ja3Var)).x(woiVar);
            case 1:
                return ((z7) t(ja3Var)).x(woiVar);
            default:
                ((z7) t(ja3Var)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.x;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new z7((byte) 0, ja3Var, (ec5) obj2, (z8) obj);
            case 1:
                return new z7((byte) 1, ja3Var, (ww4) obj2, (z8) obj);
            default:
                return new z7((byte) 2, ja3Var, (rbh) obj2, (SessionWorker) obj);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = 0;
        Object obj2 = this.x;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                ec5 ec5Var = (ec5) obj3;
                if (ec5Var.a) {
                    x8 x8Var = (x8) ((z8) obj2);
                    if (x8Var.d || x8Var.g) {
                        i = ec5Var.c;
                    }
                }
                return new Integer(i);
            case 1:
                d26.N(obj);
                ww4 ww4Var = (ww4) obj3;
                if (ww4Var.a) {
                    w8 w8Var = (w8) ((z8) obj2);
                    if (w8Var.e || w8Var.g) {
                        i = ww4Var.c;
                    }
                }
                return new Integer(i);
            default:
                d26.N(obj);
                ((rbh) obj3).b(((SessionWorker) obj2).i.c);
                return woi.a;
        }
    }
}
