package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ct4 {
    public final yy0 a;
    public final wu4 b;

    public ct4(yy0 yy0Var, wu4 wu4Var) {
        yy0Var.getClass();
        wu4Var.getClass();
        this.a = yy0Var;
        this.b = wu4Var;
        new ef8("EpisodeAirTimeSync");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(wv0 wv0Var, ArrayList arrayList, la3 la3Var) {
        at4 at4Var;
        wv0 wv0Var2;
        List list;
        List list2;
        wv0 wv0Var3;
        ArrayList arrayList2 = arrayList;
        if (la3Var instanceof at4) {
            at4Var = (at4) la3Var;
            int i = at4Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                at4Var.z = i - Integer.MIN_VALUE;
            } else {
                at4Var = new at4(this, la3Var);
            }
        } else {
            at4Var = new at4(this, la3Var);
        }
        Object objO = at4Var.x;
        int i2 = at4Var.z;
        boolean z = false;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                List list3 = at4Var.w;
                wv0Var2 = at4Var.v;
                d26.N(objO);
                list = list3;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                List list4 = at4Var.w;
                wv0Var3 = at4Var.v;
                d26.N(objO);
                list2 = list4;
            }
            Integer num = (Integer) objO;
            int iIntValue = num != null ? num.intValue() : 0;
            list2.size();
            Objects.toString(wv0Var3);
            return new Integer(iIntValue);
        }
        d26.N(objO);
        if (arrayList2.isEmpty()) {
            return new Integer(0);
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList3.add(((b3d) obj).a);
        }
        List listY1 = ql2.y1(ql2.C1(arrayList3));
        vt vtVar = new vt(this, ja3Var, (byte) 7);
        at4Var.v = wv0Var;
        at4Var.w = arrayList2;
        at4Var.z = 1;
        objO = ul8.o(listY1, 900, vtVar, at4Var);
        if (objO != jc3Var) {
            wv0Var2 = wv0Var;
            list = arrayList2;
        }
        return jc3Var;
        Iterable<lv4> iterable = (Iterable) objO;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (lv4 lv4Var : iterable) {
            linkedHashMap.put(new iji(lv4Var.b, new Integer(lv4Var.c), new Integer(lv4Var.d)), lv4Var.h);
        }
        ArrayList arrayListW = tb2.w(list);
        for (Object obj2 : list) {
            b3d b3dVar = (b3d) obj2;
            iji ijiVar = new iji(b3dVar.a, Integer.valueOf(b3dVar.b), Integer.valueOf(b3dVar.c));
            if (linkedHashMap.containsKey(ijiVar) && !e77.i(linkedHashMap.get(ijiVar), b3dVar.d)) {
                arrayListW.add(obj2);
            }
        }
        if (arrayListW.isEmpty()) {
            return new Integer(0);
        }
        bt4 bt4Var = new bt4((byte) (z ? 1 : 0), ja3Var, (Object) this, arrayListW);
        at4Var.v = wv0Var2;
        at4Var.w = list;
        at4Var.z = 2;
        objO = this.a.b(wv0Var2, bt4Var, at4Var);
        if (objO != jc3Var) {
            list2 = list;
            wv0Var3 = wv0Var2;
            Integer num2 = (Integer) objO;
            if (num2 != null) {
            }
            list2.size();
            Objects.toString(wv0Var3);
            return new Integer(iIntValue);
        }
        return jc3Var;
    }
}
