package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x77 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;

    public /* synthetic */ x77(List list, byte b) {
        this.q = b;
        this.t = list;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[LOOP:0: B:18:0x0052->B:29:0x0082, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[LOOP:2: B:35:0x008d->B:46:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00be A[SYNTHETIC] */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Object next;
        String str;
        k3b k3bVar;
        String str2;
        Object next2;
        String str3;
        String str4;
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zr4.s(list, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ut5 ut5Var = (ut5) list.get(i);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        u03.d.getClass();
                        np2 np2Var = akd.v;
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(np2Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        ut5Var.p(uu5Var, 0);
                        uu5Var.r(true);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                hw7.a(list, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                uh7.B(list, (uu5) obj, nal.K(1));
                return woiVar;
            case 4:
                ((Integer) obj2).getClass();
                z6e.q(list, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                if (list.size() == 1) {
                    String str5 = (String) ql2.k1(list);
                    int iU0 = xcg.U0(charSequence, str5, iIntValue2, false, 4);
                    if (iU0 >= 0) {
                        k3bVar = new k3b(Integer.valueOf(iU0), str5);
                    } else {
                        k3bVar = null;
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    u47 u47Var = new u47(iIntValue2, charSequence.length(), 1);
                    boolean z = charSequence instanceof String;
                    int i2 = u47Var.u;
                    int i3 = u47Var.t;
                    if (z) {
                        if ((i2 <= 0 || iIntValue2 > i3) && (i2 >= 0 || i3 > iIntValue2)) {
                            k3bVar = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        k3bVar = new k3b(Integer.valueOf(iIntValue2), str3);
                                    } else if (iIntValue2 != i3) {
                                        iIntValue2 += i2;
                                    } else {
                                        k3bVar = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence, iIntValue2, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    k3bVar = new k3b(Integer.valueOf(iIntValue2), str3);
                                } else if (iIntValue2 != i3) {
                                    iIntValue2 += i2;
                                } else {
                                    k3bVar = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || iIntValue2 > i3) && (i2 >= 0 || i3 > iIntValue2)) {
                        k3bVar = null;
                    } else {
                        int i4 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    k3bVar = new k3b(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    k3bVar = null;
                                }
                            } while (!xcg.e1(str2, 0, charSequence, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                k3bVar = new k3b(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                k3bVar = null;
                            }
                        }
                    }
                }
                if (k3bVar != null) {
                    return new k3b(k3bVar.q, Integer.valueOf(((String) k3bVar.t).length()));
                }
                return null;
        }
    }

    public /* synthetic */ x77(List list, int i, byte b) {
        this.q = b;
        this.t = list;
    }
}
