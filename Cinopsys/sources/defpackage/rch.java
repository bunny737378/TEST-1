package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class rch {
    public static final qpb b = new qpb("engagement_install_timestamp");
    public static final qpb c = new qpb("tips_retired");
    public static final qpb d = new qpb("tips_last_shown_at");
    public static final qpb e = new qpb("tips_first_open_at");
    public final eo3 a;

    public rch(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, LinkedHashSet linkedHashSet, la3 la3Var) {
        mch mchVar;
        if (la3Var instanceof mch) {
            mchVar = (mch) la3Var;
            int i = mchVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mchVar.x = i - Integer.MIN_VALUE;
            } else {
                mchVar = new mch(this, la3Var);
            }
        } else {
            mchVar = new mch(this, la3Var);
        }
        Object obj = mchVar.v;
        int i2 = mchVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ib8 ib8Var = new ib8((byte) 2, j, null, linkedHashSet);
            mchVar.x = 1;
            Object objE = jn4.E(this.a, ib8Var, mchVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, la3 la3Var) {
        nch nchVar;
        if (la3Var instanceof nch) {
            nchVar = (nch) la3Var;
            int i = nchVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nchVar.x = i - Integer.MIN_VALUE;
            } else {
                nchVar = new nch(this, la3Var);
            }
        } else {
            nchVar = new nch(this, la3Var);
        }
        Object obj = nchVar.v;
        int i2 = nchVar.x;
        byte b2 = 1;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            et8 et8Var = new et8(new qpb("tip_n_" + str), ja3Var, b2);
            nchVar.x = 1;
            Object objE = jn4.E(this.a, et8Var, nchVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, la3 la3Var) {
        och ochVar;
        if (la3Var instanceof och) {
            ochVar = (och) la3Var;
            int i = ochVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ochVar.x = i - Integer.MIN_VALUE;
            } else {
                ochVar = new och(this, la3Var);
            }
        } else {
            ochVar = new och(this, la3Var);
        }
        Object obj = ochVar.v;
        int i2 = ochVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 18);
            ochVar.x = 1;
            Object objE = jn4.E(this.a, w41Var, ochVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(la3 la3Var) {
        pch pchVar;
        int i;
        if (la3Var instanceof pch) {
            pchVar = (pch) la3Var;
            int i2 = pchVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pchVar.x = i2 - Integer.MIN_VALUE;
            } else {
                pchVar = new pch(this, la3Var);
            }
        } else {
            pchVar = new pch(this, la3Var);
        }
        Object objV = pchVar.v;
        int i3 = pchVar.x;
        if (i3 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            pchVar.x = 1;
            objV = bf3.v(rg5VarB, pchVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        t3a t3aVar = (t3a) objV;
        Set setEntrySet = t3aVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = setEntrySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (edg.E0(((qpb) ((Map.Entry) next).getKey()).a, "tip_n_", false)) {
                arrayList.add(next);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Map.Entry entry = (Map.Entry) obj;
            String strF1 = xcg.f1(((qpb) entry.getKey()).a, "tip_n_");
            Object value = entry.getValue();
            value.getClass();
            linkedHashMap.put(strF1, (Integer) value);
        }
        Set set = (Set) t3aVar.c(c);
        if (set == null) {
            set = tp4.q;
        }
        Set set2 = set;
        Long l = (Long) t3aVar.c(d);
        long jLongValue = l != null ? l.longValue() : 0L;
        Long l2 = (Long) t3aVar.c(e);
        return new xch(set2, jLongValue, l2 != null ? l2.longValue() : 0L, linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        qch qchVar;
        if (la3Var instanceof qch) {
            qchVar = (qch) la3Var;
            int i = qchVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qchVar.x = i - Integer.MIN_VALUE;
            } else {
                qchVar = new qch(this, la3Var);
            }
        } else {
            qchVar = new qch(this, la3Var);
        }
        Object obj = qchVar.v;
        int i2 = qchVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            sse sseVar = new sse(str, ja3Var, (byte) 19);
            qchVar.x = 1;
            Object objE = jn4.E(this.a, sseVar, qchVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
