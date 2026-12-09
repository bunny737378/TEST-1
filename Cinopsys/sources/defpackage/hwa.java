package defpackage;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hwa {
    public static final LinkedHashMap a;

    static {
        ws4 ws4Var = wv0.z;
        int iQ = kk8.Q(rl2.t0(ws4Var, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            linkedHashMap.put(bjb.p("seed_ledger_", ((wv0) g2Var.next()).name()), Boolean.TRUE);
        }
        ws4 ws4Var2 = wv0.z;
        ArrayList arrayListU = tb2.u(ws4Var2);
        g2 g2Var2 = new g2(ws4Var2);
        while (g2Var2.hasNext()) {
            wv0 wv0Var = (wv0) g2Var2.next();
            vl2.x0(arrayListU, bn1.O(bjb.p("seed_rejected_stamped_", wv0Var.name()), bjb.p("seed_rejected_", wv0Var.name())));
        }
        int iQ2 = kk8.Q(rl2.t0(arrayListU, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
        int size = arrayListU.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListU.get(i);
            i++;
            linkedHashMap2.put(obj, Boolean.FALSE);
        }
        a = jk8.W(linkedHashMap, linkedHashMap2);
    }

    public static byte[] a(Number number) {
        long jLongValue = number.longValue();
        ArrayList arrayList = new ArrayList();
        while (((-128) & jLongValue) != 0) {
            arrayList.add(Byte.valueOf((byte) ((127 & jLongValue) | 128)));
            jLongValue >>>= 7;
        }
        arrayList.add(Byte.valueOf((byte) jLongValue));
        return ql2.s1(arrayList);
    }

    public static byte[] b(int i, byte[] bArr) {
        return ze0.b1(ze0.b1(new byte[]{(byte) i}, a(Integer.valueOf(bArr.length))), bArr);
    }

    public static boolean c(File file) {
        if (!file.isFile() || file.length() <= 1000000) {
            return false;
        }
        File file2 = new File(file.getParentFile(), bjb.D(file.getName(), ".trim"));
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 65536));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 65536);
                    new gwa(dataInputStream, bufferedOutputStream).c(file.length());
                    bufferedOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    dataInputStream.close();
                    if (file2.renameTo(file)) {
                        file2.delete();
                        return true;
                    }
                    throw new IllegalStateException(("could not replace " + file.getName()).toString());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    nal.g(dataInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            file2.delete();
            throw th5;
        }
    }
}
