package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class lka implements u4b {
    public final List a;
    public final int b;
    public final boolean c;

    public lka(List list) {
        boolean z;
        int i;
        this.a = list;
        Iterator it = list.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer num = ((ika) it.next()).a;
            if (num != null) {
                iIntValue = num.intValue();
            }
            i3 += iIntValue;
        }
        this.b = i3;
        List list2 = this.a;
        if (list2.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((ika) it2.next()).a == null) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        this.c = z;
        List list3 = this.a;
        if (!list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                Integer num2 = ((ika) it3.next()).a;
                if ((num2 != null ? num2.intValue() : Integer.MAX_VALUE) <= 0) {
                    ds.i("Failed requirement.");
                    throw null;
                }
            }
        }
        List list4 = this.a;
        if (list4.isEmpty()) {
            i = 0;
        } else {
            Iterator it4 = list4.iterator();
            i = 0;
            while (it4.hasNext()) {
                if (((ika) it4.next()).a == null && (i = i + 1) < 0) {
                    bn1.a0();
                    throw null;
                }
            }
        }
        if (i <= 1) {
            return;
        }
        List list5 = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list5) {
            if (((ika) obj).a == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((ika) obj2).b);
        }
        vbd.r(arrayList2, ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.", "At most one variable-length numeric field in a row is allowed, but got several: ");
        throw null;
    }

    @Override // defpackage.u4b
    public final Object a(sa3 sa3Var, CharSequence charSequence, int i) {
        charSequence.getClass();
        int i2 = this.b;
        if (i + i2 > charSequence.length()) {
            return new m4b(i, new ok5((Object) this, (byte) 15));
        }
        m1d m1dVar = new m1d();
        while (m1dVar.q + i < charSequence.length() && qsh.t(charSequence.charAt(m1dVar.q + i))) {
            m1dVar.q++;
        }
        if (m1dVar.q < i2) {
            return new m4b(i, new ly9((Object) m1dVar, (Object) this, (byte) 6));
        }
        List list = this.a;
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            Integer num = ((ika) list.get(i3)).a;
            int iIntValue = (num != null ? num.intValue() : (m1dVar.q - i2) + 1) + i;
            kka kkaVarA = ((ika) list.get(i3)).a(sa3Var, charSequence, i, iIntValue);
            if (kkaVarA != null) {
                return new m4b(i, new rz4((Object) charSequence.subSequence(i, iIntValue).toString(), i3, (Object) this, (Object) kkaVarA, (byte) 1));
            }
            i3++;
            i = iIntValue;
        }
        return Integer.valueOf(i);
    }

    public final String b() {
        List<ika> list = this.a;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (ika ikaVar : list) {
            Integer num = ikaVar.a;
            arrayList.add((num == null ? "at least one digit" : num + " digits") + " for " + ikaVar.b);
        }
        boolean z = this.c;
        int i = this.b;
        if (z) {
            return "a number with at least " + i + " digits: " + arrayList;
        }
        return "a number with exactly " + i + " digits: " + arrayList;
    }

    public final String toString() {
        return b();
    }
}
