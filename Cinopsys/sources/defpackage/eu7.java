package defpackage;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class eu7 {
    public static iu7 a(tui tuiVar, int i, int i2, int i3, boolean z, Integer num, Integer num2, int i4, Integer num3) {
        uja ujaVar;
        boolean z2;
        tuiVar.getClass();
        pw7 pw7VarW = bn1.w();
        pw7VarW.add(b(cu7.q, Integer.valueOf(i), tuiVar.b));
        pw7VarW.add(b(cu7.w, num, tuiVar.c));
        pw7VarW.add(b(cu7.t, Integer.valueOf(i2), tuiVar.d));
        pw7VarW.add(b(cu7.u, Integer.valueOf(i3), tuiVar.e));
        pw7VarW.add(b(cu7.x, num2, i4));
        pw7VarW.add(b(cu7.v, num3, tuiVar.f));
        pw7 pw7VarN = bn1.n(pw7VarW);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = pw7VarN.listIterator(0);
        while (true) {
            ow7 ow7Var = (ow7) listIterator;
            boolean zHasNext = ow7Var.hasNext();
            ujaVar = uja.t;
            if (!zHasNext) {
                break;
            }
            Object next = ow7Var.next();
            if (((gu7) next).d.compareTo(ujaVar) >= 0) {
                arrayList.add(next);
            }
        }
        if (!pw7VarN.isEmpty()) {
            ListIterator listIterator2 = pw7VarN.listIterator(0);
            while (true) {
                ow7 ow7Var2 = (ow7) listIterator2;
                if (!ow7Var2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (((gu7) ow7Var2.next()).d == uja.v) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = !arrayList.isEmpty();
        ArrayList arrayList2 = new ArrayList();
        ListIterator listIterator3 = pw7VarN.listIterator(0);
        while (true) {
            ow7 ow7Var3 = (ow7) listIterator3;
            if (!ow7Var3.hasNext()) {
                return new iu7(ayc.k0(pw7VarN), z3, ql2.R0(arrayList2, ",", null, null, new et6((byte) 27), 30), arrayList.size(), z2, z);
            }
            Object next2 = ow7Var3.next();
            if (((gu7) next2).d.compareTo(ujaVar) >= 0) {
                arrayList2.add(next2);
            }
        }
    }

    public static gu7 b(cu7 cu7Var, Integer num, int i) {
        uja ujaVar = uja.q;
        if (num == null || i <= 0) {
            return new gu7(cu7Var, num, i, ujaVar);
        }
        int iIntValue = (int) ((num.intValue() / i) * 100.0f);
        if (iIntValue >= 100) {
            ujaVar = uja.v;
        } else if (iIntValue >= 90) {
            ujaVar = uja.u;
        } else if (iIntValue >= 75) {
            ujaVar = uja.t;
        }
        return new gu7(cu7Var, num, i, ujaVar);
    }
}
