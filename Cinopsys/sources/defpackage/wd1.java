package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class wd1 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd1(mp3 mp3Var, mfc mfcVar, yb3 yb3Var, ut5 ut5Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 1;
        this.y = mp3Var;
        this.z = yb3Var;
        this.A = ut5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((wd1) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.A;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                return new wd1(obj3, obj2, obj, ja3Var, (byte) 0);
            case 1:
                return new wd1((mp3) obj3, (mfc) null, (yb3) obj2, (ut5) obj, ja3Var);
            default:
                return new wd1(obj3, obj2, obj, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        File databasePath;
        String absolutePath;
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ngd ngdVar = (ngd) obj4;
                djd djdVar = (djd) obj3;
                String str = (String) obj2;
                this.x = true;
                str.getClass();
                String str2 = (str.equals(":memory:") || (databasePath = ngdVar.c.a.getDatabasePath(str)) == null || (absolutePath = databasePath.getAbsolutePath()) == null) ? str : absolutePath;
                g05 g05Var = new g05(str2, (ngdVar.a || ngdVar.b || str2.equals(":memory:")) ? false : true);
                Object objS = qt.S(g05Var.a, new ee1(g05Var, new j1d(), null, ngdVar, djdVar, str2, str2), this);
                return objS == jc3Var ? jc3Var : objS;
            case 1:
                mp3 mp3Var = (mp3) obj4;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mp3Var.getClass();
                ip3 ip3Var = new ip3(mp3Var, (yb3) obj3, (ut5) obj2, null);
                this.x = true;
                Object objH = dtk.H(this, ip3Var);
                return objH == jc3Var ? jc3Var : objH;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    Object objE = ((k6b) obj4).e((qfi) obj3, (ut5) obj2, this);
                    return objE == jc3Var ? jc3Var : objE;
                }
                if (z3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd1(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
