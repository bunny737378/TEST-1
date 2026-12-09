package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.feature.widget.WidgetMarkWatchedWorker;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class l7j extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l7j(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((l7j) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((l7j) v((ja3) obj2, (String) obj)).x(woiVar);
            case 2:
                return ((l7j) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((l7j) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((l7j) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new l7j((byte) 0, ja3Var, (ew0) this.y, (m7j) obj2);
            case 1:
                l7j l7jVar = new l7j((jjj) obj2, ja3Var);
                l7jVar.y = obj;
                return l7jVar;
            case 2:
                return new l7j((byte) 2, ja3Var, (l7k) this.y, (kv6) obj2);
            case 3:
                return new l7j((byte) 3, ja3Var, (String) this.y, (WidgetMarkWatchedWorker) obj2);
            default:
                return new l7j((byte) 4, ja3Var, (az3) this.y, (et5) obj2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long jW;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.z;
        jc3 jc3Var = jc3.q;
        String str = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rd4 rd4VarB0 = leg.b0(((ew0) this.y).o, new ryi((byte) 4), leg.g);
                m7 m7Var = new m7((m7j) obj2, (byte) 16);
                this.x = true;
                Object objA = rd4VarB0.a(new b83((Serializable) new m1d(), (sg5) m7Var, (byte) 2), this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            case 1:
                String str2 = (String) this.y;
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
                n2k n2kVar = ((jjj) obj2).a;
                this.y = null;
                this.x = true;
                n2kVar.getClass();
                bm2 bm2Var = n2kVar.a;
                Object objE = bm2Var.e(qo6.b, "sync/favorites/all", new rdi(str2, str, (byte) 8), new m2k(bm2Var, (byte) 0), this);
                return objE == jc3Var ? jc3Var : objE;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                Context applicationContext = ((l7k) this.y).a.getApplicationContext();
                applicationContext.getClass();
                this.x = true;
                obj = nsf.a(applicationContext).b((kv6) obj2, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                qt6 qt6VarA = ((pv6) obj).a();
                ti1 ti1Var = qt6VarA instanceof ti1 ? (ti1) qt6VarA : null;
                if (ti1Var != null) {
                    return ti1Var.a;
                }
                return null;
            case 3:
                String str3 = (String) this.y;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    Long l = (Long) m7k.a.get(str3);
                    if (l != null) {
                        jW = l.longValue();
                    } else {
                        gu3 gu3Var = gu3.a;
                        jW = gu3.w();
                    }
                    gu3 gu3Var2 = gu3.a;
                    long jW2 = 1400 - (gu3.w() - jW);
                    if (jW2 > 0) {
                        this.x = true;
                        if (bf3.p(jW2, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                m7k.a.remove(str3);
                ef8 ef8Var = t8k.a;
                t8k.c(((WidgetMarkWatchedWorker) obj2).a);
                return woiVar;
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    az3 az3Var = (az3) this.y;
                    this.x = true;
                    if (az3Var.C(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((et5) obj2).b();
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7j(jjj jjjVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = jjjVar;
    }
}
