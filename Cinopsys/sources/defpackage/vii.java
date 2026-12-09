package defpackage;

import android.database.SQLException;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class vii extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ Object y;
    public final /* synthetic */ eji z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vii(eji ejiVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ejiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        ugg uggVar = (ugg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((vii) v(ja3Var, uggVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        eji ejiVar = this.z;
        switch (b) {
            case 0:
                vii viiVar = new vii(ejiVar, ja3Var, (byte) 0);
                viiVar.y = obj;
                return viiVar;
            default:
                vii viiVar2 = new vii(ejiVar, ja3Var, (byte) 1);
                viiVar2.y = obj;
                return viiVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ugg uggVar;
        Object objC;
        Object objE;
        ugg uggVar2;
        Object objC2;
        xka[] xkaVarArr;
        xka xkaVar;
        byte b = this.w;
        rfi rfiVar = rfi.t;
        jc3 jc3Var = jc3.q;
        boolean z = true;
        eji ejiVar = this.z;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                byte b2 = this.x;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            uggVar = (ugg) this.y;
                            d26.N(obj);
                            objC = obj;
                        } else {
                            if (b2 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                            objE = obj;
                        }
                        return (Set) objE;
                    }
                    d26.N(obj);
                    uggVar = (ugg) this.y;
                    this.y = uggVar;
                    this.x = (byte) 1;
                    objC = uggVar.c(this);
                    if (objC == jc3Var) {
                        return jc3Var;
                    }
                    if (!((Boolean) objC).booleanValue()) {
                        vt vtVar = new vt(ejiVar, ja3Var, (byte) 25);
                        this.y = null;
                        this.x = (byte) 2;
                        objE = uggVar.e(rfiVar, vtVar, this);
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                        return (Set) objE;
                    }
                } catch (SQLException unused) {
                }
                return tp4.q;
            default:
                byte b3 = this.x;
                woi woiVar = woi.a;
                if (b3 != 0) {
                    if (b3 == 1) {
                        uggVar2 = (ugg) this.y;
                        d26.N(obj);
                        objC2 = obj;
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                uggVar2 = (ugg) this.y;
                this.y = uggVar2;
                this.x = (byte) 1;
                objC2 = uggVar2.c(this);
                if (objC2 == jc3Var) {
                    return jc3Var;
                }
                if (!((Boolean) objC2).booleanValue()) {
                    bc4 bc4Var = (bc4) ejiVar.h;
                    long[] jArr = (long[]) bc4Var.d;
                    ReentrantLock reentrantLock = (ReentrantLock) bc4Var.c;
                    reentrantLock.lock();
                    try {
                        if (bc4Var.a) {
                            boolean z2 = false;
                            bc4Var.a = false;
                            int length = jArr.length;
                            xkaVarArr = new xka[length];
                            int i = 0;
                            boolean z3 = false;
                            while (i < length) {
                                if (jArr[i] > 0) {
                                    z2 = z;
                                }
                                boolean[] zArr = (boolean[]) bc4Var.b;
                                if (z2 != zArr[i]) {
                                    zArr[i] = z2;
                                    xkaVar = z2 ? xka.t : xka.u;
                                    z3 = true;
                                } else {
                                    xkaVar = xka.q;
                                }
                                xkaVarArr[i] = xkaVar;
                                i++;
                                z = true;
                                z2 = false;
                            }
                            if (!z3) {
                                xkaVarArr = null;
                            }
                            reentrantLock.unlock();
                        } else {
                            reentrantLock.unlock();
                            xkaVarArr = null;
                        }
                        if (xkaVarArr != null) {
                            cji cjiVar = new cji(xkaVarArr, ejiVar, uggVar2, (ja3) null);
                            this.y = null;
                            this.x = (byte) 2;
                            if (uggVar2.e(rfiVar, cjiVar, this) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                return woiVar;
        }
    }
}
