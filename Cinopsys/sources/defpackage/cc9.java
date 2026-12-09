package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cc9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ cd9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc9(cd9 cd9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = cd9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = (List) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((cc9) v(ja3Var, list)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cd9 cd9Var = this.z;
        switch (b) {
            case 0:
                cc9 cc9Var = new cc9(cd9Var, ja3Var, (byte) 0);
                cc9Var.y = obj;
                return cc9Var;
            default:
                cc9 cc9Var2 = new cc9(cd9Var, ja3Var, (byte) 1);
                cc9Var2.y = obj;
                return cc9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        cd9 cd9Var = this.z;
        jc3 jc3Var = jc3.q;
        byte b2 = 10;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                List list = (List) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    mv9 mv9Var = cd9Var.c;
                    this.y = null;
                    this.x = true;
                    mv9Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT backend_id, tmdb_id FROM movies WHERE backend_id IN (");
                    String strQ = lra.q(")", sb, list);
                    obj = leg.M0(this, new nw1(strQ, list, ja3Var, (byte) 15), mv9Var.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Iterable<du9> iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
                for (du9 du9Var : iterable) {
                    arrayList.add(new oy6(du9Var.b, du9Var.a));
                }
                return arrayList;
            default:
                List list2 = (List) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ate ateVar = cd9Var.d;
                    this.y = null;
                    this.x = true;
                    ateVar.getClass();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SELECT backend_id, tmdb_id FROM shows WHERE backend_id IN (");
                    String strQ2 = lra.q(")", sb2, list2);
                    obj = leg.M0(this, new mud(strQ2, list2, ja3Var, b2), ateVar.a, true, false);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                Iterable<ase> iterable2 = (Iterable) obj;
                ArrayList arrayList2 = new ArrayList(rl2.t0(iterable2, 10));
                for (ase aseVar : iterable2) {
                    arrayList2.add(new oy6(aseVar.b, aseVar.a));
                }
                return arrayList2;
        }
    }
}
