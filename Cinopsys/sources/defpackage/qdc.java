package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qdc extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ tdb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qdc(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 3;
        List list = (List) obj;
        tdb tdbVar = (tdb) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                qdc qdcVar = new qdc(i, ja3Var, (byte) 0);
                qdcVar.x = list;
                qdcVar.y = tdbVar;
                return qdcVar.x(woiVar);
            default:
                qdc qdcVar2 = new qdc(i, ja3Var, (byte) 1);
                qdcVar2.x = list;
                qdcVar2.y = tdbVar;
                return qdcVar2.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer, java.lang.String, wh9] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ?? r7;
        byte b = this.w;
        ?? r2 = 0;
        mp4 mp4Var = mp4.q;
        switch (b) {
            case 0:
                List<lt7> list = this.x;
                tdb tdbVar = this.y;
                d26.N(obj);
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                for (lt7 lt7Var : list) {
                    mx6 mx6Var = (mx6) tdbVar.get(lt7Var.a);
                    if (mx6Var != null) {
                        boolean zIsEmpty = mx6Var.isEmpty();
                        r7 = mx6Var;
                        if (zIsEmpty) {
                            r7 = r2;
                        }
                        if (r7 == 0) {
                            r7 = lt7Var.k;
                            if (r7 == 0) {
                                r7 = mp4Var;
                            }
                        }
                    } else {
                        r7 = lt7Var.k;
                        if (r7 == 0) {
                            r7 = mp4Var;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(rl2.t0(r7, 10));
                    Iterator it = r7.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new rqb(r2, r2, (String) it.next(), r2));
                    }
                    arrayList.add(new kt7(lt7Var.a, lt7Var.b, lt7Var.c, lt7Var.e, lt7Var.d, lt7Var.f, lt7Var.h, lt7Var.i, lt7Var.j, arrayList2));
                    r2 = 0;
                }
                return arrayList;
            default:
                List<yld> list2 = this.x;
                tdb tdbVar2 = this.y;
                d26.N(obj);
                ArrayList arrayList3 = new ArrayList(rl2.t0(list2, 10));
                for (yld yldVar : list2) {
                    Set set = gmd.a;
                    String str = yldVar.f;
                    String str2 = yldVar.g;
                    str.getClass();
                    str2.getClass();
                    boolean z = gmd.h(str, str2, "") != null;
                    String str3 = yldVar.b;
                    String str4 = yldVar.e;
                    boolean z2 = yldVar.c != null;
                    mx6 mx6VarH0 = ayc.h0(fcb.y(yldVar.f, str2, yldVar.h));
                    List list3 = (List) tdbVar2.get(yldVar.b);
                    if (list3 == null) {
                        list3 = mp4Var;
                    }
                    ArrayList arrayList4 = new ArrayList(rl2.t0(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(new rqb(null, null, (String) it2.next(), null));
                    }
                    arrayList3.add(new kld(str3, str4, z, z2, mx6VarH0, arrayList4));
                }
                return arrayList3;
        }
    }
}
