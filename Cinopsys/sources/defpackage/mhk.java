package defpackage;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class mhk {
    public static final byte[] a = new byte[0];

    static {
        xt1 xt1Var = xt1.v;
        xt1[] xt1VarArr = {pp6.j("efbbbf"), pp6.j("feff"), pp6.j("fffe0000"), pp6.j("fffe"), pp6.j("0000feff")};
        ArrayList arrayList = new ArrayList(new he0(xt1VarArr, false));
        ul2.v0(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(-1);
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < 5) {
            arrayList2.set(bn1.j(arrayList, xt1VarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((xt1) arrayList.get(0)).d() <= 0) {
            ds.i("the empty byte string is not a supported option");
            return;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            xt1 xt1Var2 = (xt1) arrayList.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < arrayList.size()) {
                xt1 xt1Var3 = (xt1) arrayList.get(i6);
                xt1Var3.getClass();
                xt1Var2.getClass();
                if (!xt1Var3.l(0, xt1Var2, xt1Var2.d())) {
                    break;
                }
                if (xt1Var3.d() == xt1Var2.d()) {
                    vbd.w("duplicate option: ", xt1Var3);
                    return;
                } else if (((Number) arrayList2.get(i6)).intValue() > ((Number) arrayList2.get(i4)).intValue()) {
                    arrayList.remove(i6);
                    ((Number) arrayList2.remove(i6)).intValue();
                } else {
                    i6++;
                }
            }
            i4 = i5;
        }
        dp1 dp1Var = new dp1();
        d26.j(0L, dp1Var, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i7 = (int) (dp1Var.t / 4);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = dp1Var.E();
        }
    }

    public static final void a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbU = bjb.u(j, "length=", ", offset=");
            sbU.append(j2);
            sbU.append(", count=");
            sbU.append(j2);
            throw new ArrayIndexOutOfBoundsException(sbU.toString());
        }
    }

    public static final void b(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final void c(ic4 ic4Var, p6b p6bVar) throws IOException {
        ic4Var.getClass();
        try {
            ArrayList arrayList = (ArrayList) ic4Var.r(p6bVar);
            int size = arrayList.size();
            IOException iOException = null;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                p6b p6bVar2 = (p6b) obj;
                try {
                    if (ic4Var.w(p6bVar2).c) {
                        c(ic4Var, p6bVar2);
                    }
                    ic4Var.u.l(p6bVar2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void d(ic4 ic4Var, p6b p6bVar) {
        ic4Var.getClass();
        p6bVar.getClass();
        try {
            ic4Var.u.l(p6bVar);
        } catch (FileNotFoundException unused) {
        }
    }

    public static final int e(int i, int i2, String str, String str2) {
        str.getClass();
        while (i < i2) {
            if (xcg.L0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(String str, char c, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int g(String str, char c, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return f(str, c, i, i2);
    }

    public static final boolean h(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final int i(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (e77.s(cCharAt, 31) <= 0 || e77.s(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int j(int i, int i2, String str) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int k(int i, int i2, String str) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static final String[] l(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean m(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int n(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    public static final int o(qyc qycVar) {
        return ((qycVar.readByte() & 255) << 16) | ((qycVar.readByte() & 255) << 8) | (qycVar.readByte() & 255);
    }

    public static final int p(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
