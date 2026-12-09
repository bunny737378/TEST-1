package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yfl {
    public final String a;
    public final boolean b;
    public final r7l c;
    public final BitSet d;
    public final BitSet e;
    public final ve0 f;
    public final ve0 g;
    public final /* synthetic */ lmk h;

    public yfl(lmk lmkVar, String str, r7l r7lVar, BitSet bitSet, BitSet bitSet2, ve0 ve0Var, ve0 ve0Var2) {
        this.h = lmkVar;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = ve0Var;
        this.g = new ve0(0);
        for (Integer num : (qe0) ve0Var2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) ve0Var2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = r7lVar;
    }

    public final void a(kkk kkkVar) {
        int iU;
        switch (kkkVar.g) {
            case 0:
                iU = ((v2l) kkkVar.i).u();
                break;
            default:
                iU = ((i3l) kkkVar.i).u();
                break;
        }
        boolean z = true;
        if (kkkVar.c != null) {
            this.e.set(iU, true);
        }
        Boolean bool = kkkVar.d;
        if (bool != null) {
            this.d.set(iU, bool.booleanValue());
        }
        if (kkkVar.e != null) {
            Integer numValueOf = Integer.valueOf(iU);
            ve0 ve0Var = this.f;
            Long l = (Long) ve0Var.get(numValueOf);
            long jLongValue = kkkVar.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                ve0Var.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (kkkVar.f != null) {
            Integer numValueOf2 = Integer.valueOf(iU);
            ve0 ve0Var2 = this.g;
            List arrayList = (List) ve0Var2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ve0Var2.put(numValueOf2, arrayList);
            }
            boolean z2 = false;
            switch (kkkVar.g) {
                case 0:
                    z = false;
                    break;
            }
            if (z) {
                arrayList.clear();
            }
            wqk.a();
            f4l f4lVar = (f4l) this.h.q;
            zrk zrkVar = f4lVar.v;
            x0l x0lVar = z0l.C0;
            String str = this.a;
            if (zrkVar.j0(str, x0lVar)) {
                switch (kkkVar.g) {
                    case 0:
                        z2 = ((v2l) kkkVar.i).z();
                        break;
                }
                if (z2) {
                    arrayList.clear();
                }
            }
            wqk.a();
            boolean zJ0 = f4lVar.v.j0(str, x0lVar);
            Long l2 = kkkVar.f;
            if (!zJ0) {
                arrayList.add(Long.valueOf(l2.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(l2.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public final u5l b(int i) {
        List list;
        t5l t5lVarA = u5l.A();
        t5lVarA.c();
        ((u5l) t5lVarA.t).B(i);
        t5lVarA.c();
        ((u5l) t5lVarA.t).E(this.b);
        r7l r7lVar = this.c;
        if (r7lVar != null) {
            t5lVarA.c();
            ((u5l) t5lVarA.t).D(r7lVar);
        }
        p7l p7lVarB = r7l.B();
        ArrayList arrayListG0 = ybl.G0(this.d);
        p7lVarB.c();
        ((r7l) p7lVarB.t).F(arrayListG0);
        ArrayList arrayListG1 = ybl.G0(this.e);
        p7lVarB.c();
        ((r7l) p7lVarB.t).D(arrayListG1);
        ve0 ve0Var = this.f;
        ArrayList arrayList = new ArrayList(ve0Var.u);
        for (Integer num : (qe0) ve0Var.keySet()) {
            int iIntValue = num.intValue();
            Long l = (Long) ve0Var.get(num);
            if (l != null) {
                g6l g6lVarX = i6l.x();
                g6lVarX.c();
                ((i6l) g6lVarX.t).y(iIntValue);
                long jLongValue = l.longValue();
                g6lVarX.c();
                ((i6l) g6lVarX.t).z(jLongValue);
                arrayList.add((i6l) g6lVarX.e());
            }
        }
        p7lVarB.c();
        ((r7l) p7lVarB.t).H(arrayList);
        ve0 ve0Var2 = this.g;
        if (ve0Var2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList(ve0Var2.u);
            for (Integer num2 : (qe0) ve0Var2.keySet()) {
                s7l s7lVarY = t7l.y();
                int iIntValue2 = num2.intValue();
                s7lVarY.c();
                ((t7l) s7lVarY.t).z(iIntValue2);
                List list2 = (List) ve0Var2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    s7lVarY.c();
                    ((t7l) s7lVarY.t).A(list2);
                }
                arrayList2.add((t7l) s7lVarY.e());
            }
            list = arrayList2;
        }
        p7lVarB.c();
        ((r7l) p7lVarB.t).J(list);
        t5lVarA.c();
        ((u5l) t5lVarA.t).C((r7l) p7lVarB.e());
        return (u5l) t5lVarA.e();
    }

    public yfl(lmk lmkVar, String str) {
        this.h = lmkVar;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new ve0(0);
        this.g = new ve0(0);
    }
}
