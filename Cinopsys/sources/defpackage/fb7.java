package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class fb7 extends y1 {
    public final va5 c;
    public final er4 d;
    public String e;

    public fb7(er4 er4Var, va5 va5Var) {
        super("application/json; charset=UTF-8");
        er4Var.getClass();
        this.d = er4Var;
        this.c = va5Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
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
        this.d.getClass();
        sc7 sc7Var = new sc7(new OutputStreamWriter(outputStream, charsetForName));
        e66 e66Var = new e66(sc7Var);
        if (this.e != null) {
            sc7Var.w();
            sc7Var.c();
            int i = sc7Var.u;
            int[] iArrCopyOf = sc7Var.t;
            if (i == iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i << 1);
                sc7Var.t = iArrCopyOf;
            }
            int i2 = sc7Var.u;
            sc7Var.u = i2 + 1;
            iArrCopyOf[i2] = 3;
            sc7Var.q.write(123);
            e66Var.g(this.e);
        }
        e66Var.c(this.c, false);
        if (this.e != null) {
            sc7Var.g('}', 3, 5);
        }
        e66Var.flush();
    }
}
