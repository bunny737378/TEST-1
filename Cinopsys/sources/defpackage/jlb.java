package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class jlb {
    public final wlb a;
    public final i23 b;

    public jlb(wlb wlbVar) {
        wlbVar.getClass();
        this.a = wlbVar;
        this.b = new i23();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v11, types: [mp4] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    public final Object a(String str, Integer num, elb elbVar, ja3 ja3Var) {
        ilb ilbVar;
        String str2;
        String str3;
        ?? arrayList;
        String strA;
        List listA;
        if (ja3Var instanceof ilb) {
            ilbVar = (ilb) ja3Var;
            int i = ilbVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                ilbVar.B = i - Integer.MIN_VALUE;
            } else {
                ilbVar = new ilb(this, ja3Var);
            }
        } else {
            ilbVar = new ilb(this, ja3Var);
        }
        Object obj = ilbVar.z;
        int i2 = ilbVar.B;
        i23 i23Var = this.b;
        try {
            if (i2 == 0) {
                d26.N(obj);
                String str4 = elbVar + "|" + klb.a(str) + "|" + num;
                String str5 = (String) i23Var.c(str4);
                if (str5 != null) {
                    return str5;
                }
                int iOrdinal = elbVar.ordinal();
                if (iOrdinal == 0) {
                    str2 = "movies";
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    str2 = "tv";
                }
                wlb wlbVar = this.a;
                ilbVar.v = str;
                ilbVar.w = num;
                ilbVar.x = elbVar;
                ilbVar.y = str4;
                ilbVar.B = 1;
                Object objA = wlbVar.a(str, "discover", str2, ilbVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
                obj = objA;
                str3 = str4;
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str3 = ilbVar.y;
                elbVar = ilbVar.x;
                num = ilbVar.w;
                str = ilbVar.v;
                d26.N(obj);
            }
            dlb dlbVarA = ((nlb) obj).a();
            if (dlbVarA == null || (listA = dlbVarA.a()) == null) {
                arrayList = 0;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    vl2.x0(arrayList2, ((tlb) it.next()).a());
                }
                arrayList = new ArrayList();
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    hlb hlbVarA = ((qlb) obj2).a();
                    if (hlbVarA != null) {
                        arrayList.add(hlbVarA);
                    }
                }
            }
            if (arrayList == 0) {
                arrayList = mp4.q;
            }
            hlb hlbVarB = klb.b(arrayList, str, num, elbVar);
            if (hlbVarB != null && (strA = hlbVarB.a()) != null) {
                i23Var.g(str3, strA);
                return strA;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return null;
    }
}
