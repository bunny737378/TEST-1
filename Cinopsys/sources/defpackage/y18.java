package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class y18 extends ojg implements xt5 {
    public final /* synthetic */ ArrayList A;
    public /* synthetic */ Set w;
    public /* synthetic */ Set x;
    public /* synthetic */ Set y;
    public /* synthetic */ Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y18(ArrayList arrayList, ja3 ja3Var) {
        super(5, ja3Var);
        this.A = arrayList;
    }

    public static final deb z(ArrayList arrayList, Set set) {
        String str;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pz7 pz7Var = (pz7) obj;
            if (pz7Var.b == wh9.v && (str = pz7Var.u) != null) {
                Integer num = pz7Var.s;
                if (set.contains(new k3b(str, Integer.valueOf(num != null ? num.intValue() : -1)))) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(wj7.H((pz7) obj2));
        }
        return ayc.m0(arrayList3);
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        y18 y18Var = new y18(this.A, (ja3) obj5);
        y18Var.w = (Set) obj;
        y18Var.x = (Set) obj2;
        y18Var.y = (Set) obj3;
        y18Var.z = (Set) obj4;
        return y18Var.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean zContains;
        Set set = this.w;
        Set set2 = this.x;
        Set set3 = this.y;
        Set set4 = this.z;
        d26.N(obj);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.A;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            pz7 pz7Var = (pz7) obj2;
            String str = pz7Var.u;
            Integer num = pz7Var.s;
            if (str != null) {
                int iOrdinal = pz7Var.b.ordinal();
                if (iOrdinal == 2) {
                    zContains = set.contains(new k3b(str, new Integer(num != null ? num.intValue() : -1)));
                } else if (iOrdinal != 3) {
                    zContains = false;
                } else {
                    Integer num2 = new Integer(num != null ? num.intValue() : -1);
                    Integer num3 = pz7Var.t;
                    zContains = set2.contains(new iji(str, num2, new Integer(num3 != null ? num3.intValue() : -1)));
                }
            } else {
                zContains = false;
            }
            if (zContains) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            arrayList3.add(wj7.H((pz7) obj3));
        }
        return new h18(ayc.m0(arrayList3), z(arrayList2, set3), z(arrayList2, set4));
    }
}
