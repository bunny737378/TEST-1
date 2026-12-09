package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class qcg implements u4b {
    public final vjk a;
    public final String b;
    public final pcg c = new pcg();

    public qcg(Collection collection, vjk vjkVar, String str) {
        int i;
        this.a = vjkVar;
        this.b = str;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.length() <= 0) {
                ds.g("Found an empty string in ".concat(this.b));
                throw null;
            }
            pcg pcgVar = this.c;
            int length = str2.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str2.charAt(i2);
                List list = pcgVar.a;
                String strValueOf = String.valueOf(cCharAt);
                int size = list.size();
                bn1.T(list.size(), size);
                int i3 = size - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > i3) {
                        i = -(i4 + 1);
                        break;
                    }
                    i = (i4 + i3) >>> 1;
                    int iZ = v76.z((String) ((k3b) list.get(i)).q, strValueOf);
                    if (iZ < 0) {
                        i4 = i + 1;
                    } else if (iZ <= 0) {
                        break;
                    } else {
                        i3 = i - 1;
                    }
                }
                if (i < 0) {
                    pcg pcgVar2 = new pcg();
                    list.add((-i) - 1, new k3b(String.valueOf(cCharAt), pcgVar2));
                    pcgVar = pcgVar2;
                } else {
                    pcgVar = (pcg) ((k3b) list.get(i)).t;
                }
            }
            if (pcgVar.b) {
                ds.g(lra.p("The string '", str2, "' was passed several times"));
                throw null;
            }
            pcgVar.b = true;
        }
        b(this.c);
    }

    public static final void b(pcg pcgVar) {
        List<k3b> list = pcgVar.a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((pcg) ((k3b) it.next()).t);
        }
        ArrayList arrayList = new ArrayList();
        for (k3b k3bVar : list) {
            String str = (String) k3bVar.q;
            pcg pcgVar2 = (pcg) k3bVar.t;
            boolean z = pcgVar2.b;
            List list2 = pcgVar2.a;
            if (z || list2.size() != 1) {
                arrayList.add(new k3b(str, pcgVar2));
            } else {
                k3b k3bVar2 = (k3b) ql2.k1(list2);
                String str2 = (String) k3bVar2.q;
                arrayList.add(new k3b(bjb.D(str, str2), (pcg) k3bVar2.t));
            }
        }
        list.clear();
        list.addAll(ql2.n1(arrayList, new y8f((byte) 12)));
    }

    @Override // defpackage.u4b
    public final Object a(sa3 sa3Var, CharSequence charSequence, int i) {
        String str;
        pcg pcgVar;
        charSequence.getClass();
        m1d m1dVar = new m1d();
        m1dVar.q = i;
        pcg pcgVar2 = this.c;
        Integer numValueOf = null;
        loop0: while (m1dVar.q <= charSequence.length()) {
            if (pcgVar2.b) {
                numValueOf = Integer.valueOf(m1dVar.q);
            }
            Iterator it = pcgVar2.a.iterator();
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                k3b k3bVar = (k3b) it.next();
                str = (String) k3bVar.q;
                pcgVar = (pcg) k3bVar.t;
            } while (!xcg.n1(charSequence, str, m1dVar.q, false));
            m1dVar.q = str.length() + m1dVar.q;
            pcgVar2 = pcgVar;
        }
        if (numValueOf == null) {
            return new m4b(i, new rz4((Object) this, i, (Object) charSequence, (Object) m1dVar, (byte) 4));
        }
        String string = charSequence.subSequence(i, numValueOf.intValue()).toString();
        vjk vjkVar = this.a;
        Object objI = vjkVar.i(sa3Var, string);
        return objI == null ? numValueOf : new m4b(i, new zi9(objI, string, vjkVar, (byte) 7));
    }
}
