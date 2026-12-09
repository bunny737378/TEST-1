package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xk8 {
    public static final z1d a = new z1d("\\*\\*(\\S(?:.*?\\S)?)\\*\\*|\\*([^*\\s](?:[^*\\n]*?[^*\\s])?)\\*|\\[([^\\]\\n]+)\\]\\(([^)\\s]+)\\)");

    public static final void a(StringBuilder sb, String str, ArrayList arrayList) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ol8 ol8VarA = a.a(i3, str);
            if (ol8VarA == null) {
                sb.append((CharSequence) str, i4, str.length());
                return;
            }
            nl8 nl8Var = ol8VarA.c;
            if (nl8Var.d(3) != null || (((i = ol8VarA.b().q - 1) < 0 || i >= str.length() || !Character.isLetterOrDigit(str.charAt(i))) && ((i2 = ol8VarA.b().t + 1) < 0 || i2 >= str.length() || !Character.isLetterOrDigit(str.charAt(i2))))) {
                sb.append((CharSequence) str, i4, ol8VarA.b().q);
                int length = sb.length();
                kl8 kl8VarD = nl8Var.d(1);
                String str2 = kl8VarD != null ? kl8VarD.a : null;
                kl8 kl8VarD2 = nl8Var.d(2);
                String str3 = kl8VarD2 != null ? kl8VarD2.a : null;
                if (str2 != null) {
                    a(sb, str2, arrayList);
                    arrayList.add(new m5h(length, sb.length(), l5h.q, null));
                } else if (str3 != null) {
                    a(sb, str3, arrayList);
                    arrayList.add(new m5h(length, sb.length(), l5h.t, null));
                } else {
                    kl8 kl8VarD3 = nl8Var.d(3);
                    kl8VarD3.getClass();
                    a(sb, kl8VarD3.a, arrayList);
                    kl8 kl8VarD4 = nl8Var.d(4);
                    kl8VarD4.getClass();
                    String str4 = kl8VarD4.a;
                    if (edg.E0(str4, "https://", true) || edg.E0(str4, "http://", true)) {
                        arrayList.add(new m5h(length, sb.length(), l5h.u, str4));
                    }
                }
                i4 = ol8VarA.b().t + 1;
                i3 = i4;
            } else {
                i3 = ol8VarA.b().q + 1;
            }
        }
    }

    public static final yk8 b(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        a(sb, str, arrayList);
        return new yk8(sb.toString(), ql2.n1(arrayList, new n75((byte) 24)));
    }
}
