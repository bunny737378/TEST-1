package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w5e implements j1a {
    public final hc3 a;
    public final b30 b;
    public yz c;
    public Integer d;

    public w5e(hc3 hc3Var, b30 b30Var) {
        this.a = hc3Var;
        this.b = b30Var;
    }

    @Override // defpackage.j1a
    public final xa9 b(ab9 ab9Var, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList arrayList = (ArrayList) list;
        List list2 = (List) arrayList.get(0);
        int i = 1;
        List list3 = (List) arrayList.get(1);
        ArrayList arrayList2 = new ArrayList(list2.size());
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(((sa9) list2.get(i2)).I(j));
        }
        if (!arrayList2.isEmpty()) {
            obj = arrayList2.get(0);
            int i3 = ((lib) obj).q;
            int size2 = arrayList2.size() - 1;
            if (1 <= size2) {
                int i4 = 1;
                while (true) {
                    Object obj4 = arrayList2.get(i4);
                    int i5 = ((lib) obj4).q;
                    if (i3 < i5) {
                        obj = obj4;
                        i3 = i5;
                    }
                    if (i4 == size2) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            obj = null;
        }
        lib libVar = (lib) obj;
        int i6 = libVar != null ? libVar.q : 0;
        ArrayList arrayList3 = new ArrayList(list3.size());
        int size3 = list3.size();
        for (int i7 = 0; i7 < size3; i7++) {
            arrayList3.add(((sa9) list3.get(i7)).I(j));
        }
        if (!arrayList3.isEmpty()) {
            obj2 = arrayList3.get(0);
            int i8 = ((lib) obj2).q;
            int size4 = arrayList3.size() - 1;
            if (1 <= size4) {
                int i9 = 1;
                while (true) {
                    Object obj5 = arrayList3.get(i9);
                    int i10 = ((lib) obj5).q;
                    if (i8 < i10) {
                        obj2 = obj5;
                        i8 = i10;
                    }
                    if (i9 == size4) {
                        break;
                    }
                    i9++;
                }
            }
        } else {
            obj2 = null;
        }
        lib libVar2 = (lib) obj2;
        Integer numValueOf = libVar2 != null ? Integer.valueOf(libVar2.q) : null;
        if (!arrayList3.isEmpty()) {
            obj3 = arrayList3.get(0);
            int i11 = ((lib) obj3).t;
            int size5 = arrayList3.size() - 1;
            if (1 <= size5) {
                while (true) {
                    Object obj6 = arrayList3.get(i);
                    int i12 = ((lib) obj6).t;
                    if (i11 < i12) {
                        obj3 = obj6;
                        i11 = i12;
                    }
                    if (i == size5) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            obj3 = null;
        }
        lib libVar3 = (lib) obj3;
        int i13 = libVar3 != null ? libVar3.t : 0;
        x5e x5eVar = x5e.a;
        int iN0 = ab9Var.N0(8.0f) + Math.max(ab9Var.N0(18.0f), i6) + (numValueOf != null ? numValueOf.intValue() : 0);
        int i14 = i6 == 0 ? (-(ab9Var.N0(8.0f) + ab9Var.N0(18.0f))) / 2 : 0;
        Integer num = this.d;
        if (num == null) {
            this.d = Integer.valueOf(i14);
        } else {
            yz yzVar = this.c;
            if (yzVar == null) {
                yzVar = new yz(num, ick.j, (Object) null, 12);
                this.c = yzVar;
            }
            if (((Number) yzVar.f.getValue()).intValue() != i14) {
                i53.A(this.a, null, null, new p12(yzVar, i14, this, (ja3) null, (byte) 13), 3);
            }
        }
        int i15 = i13;
        return ab9Var.a0(iN0, i15, np4.q, new if2((byte) 3, i14, i15, arrayList2, this, arrayList3));
    }
}
