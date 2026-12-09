package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes2.dex */
public final class sy extends ojg implements ut5 {
    public final /* synthetic */ byte w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sy(byte b) {
        super(2, null);
        this.w = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((sy) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((sy) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                ((sy) v((ja3) obj2, (rg5) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((sy) v((ja3) obj2, (String) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((sy) v((ja3) obj2, (Throwable) obj)).x(woiVar);
                return Boolean.TRUE;
            case 5:
                ((sy) v((ja3) obj2, (hqd) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((sy) v((ja3) obj2, (hqd) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((sy) v((ja3) obj2, (String) obj)).x(woiVar);
                return Boolean.TRUE;
            case 8:
                ((sy) v((ja3) obj2, (String) obj)).x(woiVar);
                return Boolean.TRUE;
            case 9:
                ((sy) v((ja3) obj2, (String) obj)).x(woiVar);
                return Boolean.FALSE;
            case 10:
                ((sy) v((ja3) obj2, (String) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((sy) v((ja3) obj2, obj)).x(woiVar);
                return Boolean.FALSE;
            default:
                ((sy) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new sy(2, ja3Var, (byte) 0);
            case 1:
                return new sy(2, ja3Var, (byte) 1);
            case 2:
                return new sy(2, ja3Var, (byte) 2);
            case 3:
                return new sy(2, ja3Var, (byte) 3);
            case 4:
                return new sy(2, ja3Var, (byte) 4);
            case 5:
                return new sy(2, ja3Var, (byte) 5);
            case 6:
                return new sy(2, ja3Var, (byte) 6);
            case 7:
                return new sy(2, ja3Var, (byte) 7);
            case 8:
                return new sy(2, ja3Var, (byte) 8);
            case 9:
                return new sy(2, ja3Var, (byte) 9);
            case 10:
                return new sy(2, ja3Var, (byte) 10);
            case 11:
                return new sy(2, ja3Var, (byte) 11);
            default:
                return new sy(2, ja3Var, (byte) 12);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                d26.N(obj);
                return Choreographer.getInstance();
            case 1:
                d26.N(obj);
                return ok0.c.getValue();
            case 2:
                d26.N(obj);
                return woiVar;
            case 3:
                d26.N(obj);
                return woiVar;
            case 4:
                d26.N(obj);
                return Boolean.TRUE;
            case 5:
                d26.N(obj);
                return woiVar;
            case 6:
                d26.N(obj);
                return woiVar;
            case 7:
                d26.N(obj);
                return Boolean.TRUE;
            case 8:
                d26.N(obj);
                return Boolean.TRUE;
            case 9:
                d26.N(obj);
                return Boolean.FALSE;
            case 10:
                d26.N(obj);
                return woiVar;
            case 11:
                d26.N(obj);
                return Boolean.FALSE;
            default:
                d26.N(obj);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sy(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
