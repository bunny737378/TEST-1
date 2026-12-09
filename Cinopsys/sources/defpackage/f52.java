package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f52 {
    public static final /* synthetic */ int a = 0;

    static {
        long j;
        long j2;
        long j3;
        h8e.o(qo6.j, new h32((byte) 29), new nz((byte) 18));
        u47 u47Var = new u47(0, 255, 1);
        ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
        Iterator it = u47Var.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                break;
            }
            int iNextInt = t47Var.nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        ql2.z1(arrayList);
        u47 u47Var2 = new u47(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(rl2.t0(u47Var2, 10));
        Iterator it2 = u47Var2.iterator();
        while (true) {
            t47 t47Var2 = (t47) it2;
            if (!t47Var2.u) {
                ql2.s1(arrayList2);
                return;
            } else {
                int iNextInt2 = t47Var2.nextInt();
                arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
            }
        }
    }

    public static final int a(int i, int i2, CharSequence charSequence) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static final void b(l42 l42Var, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) l42Var) + ", wrong digit: " + l42Var.charAt(i) + " at position " + i);
    }
}
