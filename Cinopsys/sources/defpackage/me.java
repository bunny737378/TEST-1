package defpackage;

import java.util.Comparator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class me implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ LinkedHashMap t;

    public /* synthetic */ me(LinkedHashMap linkedHashMap, byte b) {
        this.q = b;
        this.t = linkedHashMap;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        Integer numValueOf2;
        byte b = this.q;
        LinkedHashMap linkedHashMap = this.t;
        switch (b) {
            case 0:
                return v76.z((Integer) linkedHashMap.get(((yd) obj).a), (Integer) linkedHashMap.get(((yd) obj2).a));
            case 1:
                t45 t45Var = (t45) obj;
                if (!(t45Var instanceof s45)) {
                    if (t45Var instanceof r45) {
                        numValueOf = Integer.valueOf(((r45) t45Var).a.m);
                    }
                    qp3.c();
                    return 0;
                }
                Integer num = (Integer) linkedHashMap.get(dr4.X((s45) t45Var));
                numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                t45 t45Var2 = (t45) obj2;
                if (!(t45Var2 instanceof s45)) {
                    if (t45Var2 instanceof r45) {
                        numValueOf2 = Integer.valueOf(((r45) t45Var2).a.m);
                    }
                    qp3.c();
                    return 0;
                }
                Integer num2 = (Integer) linkedHashMap.get(dr4.X((s45) t45Var2));
                numValueOf2 = Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE);
                return numValueOf.compareTo(numValueOf2);
            case 2:
                Integer num3 = (Integer) linkedHashMap.get(((pz7) obj).a);
                Integer numValueOf3 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                Integer num4 = (Integer) linkedHashMap.get(((pz7) obj2).a);
                return numValueOf3.compareTo(Integer.valueOf(num4 != null ? num4.intValue() : 0));
            case 3:
                Integer num5 = (Integer) linkedHashMap.get(((pz7) obj2).a);
                Integer numValueOf4 = Integer.valueOf(num5 != null ? num5.intValue() : 0);
                Integer num6 = (Integer) linkedHashMap.get(((pz7) obj).a);
                return numValueOf4.compareTo(Integer.valueOf(num6 != null ? num6.intValue() : 0));
            case 4:
                return v76.z((ea8) linkedHashMap.get((an5) obj), (ea8) linkedHashMap.get((an5) obj2));
            default:
                return v76.z((String) linkedHashMap.get(dbb.J((rvb) obj2)), (String) linkedHashMap.get(dbb.J((rvb) obj)));
        }
    }
}
