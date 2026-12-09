package defpackage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class rsi extends y1 {
    public cw5 c;

    public static boolean d(boolean z, BufferedWriter bufferedWriter, String str, Object obj) throws IOException {
        if (obj != null && !mn3.c(obj)) {
            if (z) {
                z = false;
            } else {
                bufferedWriter.write("&");
            }
            bufferedWriter.write(str);
            String strC = w42.a.c(obj instanceof Enum ? pa5.b((Enum) obj).d : obj.toString());
            if (strC.length() != 0) {
                bufferedWriter.write("=");
                bufferedWriter.write(strC);
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    @Override // defpackage.tbg
    public final void b(OutputStream outputStream) throws IOException {
        Charset charsetForName;
        oo6 oo6Var = this.a;
        if (oo6Var != null) {
            TreeMap treeMap = oo6Var.c;
            Locale locale = Locale.US;
            String str = (String) treeMap.get("charset".toLowerCase(locale));
            charsetForName = null;
            if ((str == null ? null : Charset.forName(str)) != null) {
                String str2 = (String) treeMap.get("charset".toLowerCase(locale));
                if (str2 != null) {
                    charsetForName = Charset.forName(str2);
                }
            } else {
                charsetForName = StandardCharsets.ISO_8859_1;
            }
        } else {
            charsetForName = StandardCharsets.ISO_8859_1;
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, charsetForName));
        boolean zD = true;
        for (Map.Entry entry : mn3.e(this.c).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String strC = w42.a.c((String) entry.getKey());
                Class<?> cls = value.getClass();
                if ((value instanceof Iterable) || cls.isArray()) {
                    Iterator it = qsh.v(value).iterator();
                    while (it.hasNext()) {
                        zD = d(zD, bufferedWriter, strC, it.next());
                    }
                } else {
                    zD = d(zD, bufferedWriter, strC, value);
                }
            }
        }
        bufferedWriter.flush();
    }
}
