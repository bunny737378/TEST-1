package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class sc7 implements Closeable, Flushable {
    public static final Pattern C = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] D = new String[128];
    public String A;
    public final boolean B;
    public final OutputStreamWriter q;
    public int[] t;
    public int u;
    public wp5 v;
    public String w;
    public String x;
    public boolean y;
    public int z;

    static {
        int i = 0;
        while (true) {
            String[] strArr = D;
            if (i > 31) {
                strArr[34] = "\\\"";
                strArr[92] = "\\\\";
                strArr[9] = "\\t";
                strArr[8] = "\\b";
                strArr[10] = "\\n";
                strArr[13] = "\\r";
                strArr[12] = "\\f";
                String[] strArr2 = (String[]) strArr.clone();
                strArr2[60] = "\\u003c";
                strArr2[62] = "\\u003e";
                strArr2[38] = "\\u0026";
                strArr2[61] = "\\u003d";
                strArr2[39] = "\\u0027";
                return;
            }
            strArr[i] = String.format("\\u%04x", Integer.valueOf(i));
            i++;
        }
    }

    public sc7(OutputStreamWriter outputStreamWriter) {
        int[] iArrCopyOf = new int[32];
        this.t = iArrCopyOf;
        this.u = 0;
        if (iArrCopyOf.length == 0) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, 0);
            this.t = iArrCopyOf;
        }
        int i = this.u;
        this.u = i + 1;
        iArrCopyOf[i] = 6;
        this.z = 2;
        this.B = true;
        this.q = outputStreamWriter;
        p(wp5.d);
    }

    public final void c() {
        int iM = m();
        if (iM == 1) {
            this.t[this.u - 1] = 2;
            i();
            return;
        }
        OutputStreamWriter outputStreamWriter = this.q;
        if (iM == 2) {
            outputStreamWriter.append((CharSequence) this.x);
            i();
            return;
        }
        if (iM == 4) {
            outputStreamWriter.append((CharSequence) this.w);
            this.t[this.u - 1] = 5;
            return;
        }
        if (iM != 6) {
            if (iM != 7) {
                ds.r("Nesting problem.");
                return;
            } else if (this.z != 1) {
                ds.r("JSON must have only one top-level value.");
                return;
            }
        }
        this.t[this.u - 1] = 7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
        int i = this.u;
        if (i > 1 || (i == 1 && this.t[i - 1] != 7)) {
            w46.k("Incomplete document");
        } else {
            this.u = 0;
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.u != 0) {
            this.q.flush();
        } else {
            ds.r("JsonWriter is closed.");
        }
    }

    public final void g(char c, int i, int i2) {
        int iM = m();
        if (iM != i2 && iM != i) {
            ds.r("Nesting problem.");
            return;
        }
        if (this.A != null) {
            w46.p("Dangling name: ", this.A);
            return;
        }
        this.u--;
        if (iM == i2) {
            i();
        }
        this.q.write(c);
    }

    public final void i() throws IOException {
        if (this.y) {
            return;
        }
        String str = this.v.a;
        OutputStreamWriter outputStreamWriter = this.q;
        outputStreamWriter.write(str);
        int i = this.u;
        for (int i2 = 1; i2 < i; i2++) {
            outputStreamWriter.write(this.v.b);
        }
    }

    public final void l() throws IOException {
        if (this.A != null) {
            if (!this.B) {
                this.A = null;
                return;
            }
            w();
        }
        c();
        this.q.write("null");
    }

    public final int m() {
        int i = this.u;
        if (i != 0) {
            return this.t[i - 1];
        }
        ds.r("JsonWriter is closed.");
        return 0;
    }

    public final void p(wp5 wp5Var) {
        Objects.requireNonNull(wp5Var);
        this.v = wp5Var;
        this.x = ",";
        if (wp5Var.c) {
            this.w = ": ";
            if (wp5Var.a.isEmpty()) {
                this.x = ", ";
            }
        } else {
            this.w = ":";
        }
        this.y = this.v.a.isEmpty() && this.v.b.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final void r(String str) throws IOException {
        String str2;
        OutputStreamWriter outputStreamWriter = this.q;
        outputStreamWriter.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = D[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        outputStreamWriter.write(str, i, i2 - i);
                    }
                    outputStreamWriter.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    outputStreamWriter.write(str, i, i2 - i);
                }
                outputStreamWriter.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            outputStreamWriter.write(str, i, length - i);
        }
        outputStreamWriter.write(34);
    }

    public final void v(Number number) throws IOException {
        w();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !C.matcher(string).matches()) {
                fn2.g("String created by ", cls, " is not a valid JSON number: ", string);
                return;
            }
        } else if (this.z != 1) {
            ds.i("Numeric values must be finite, but was ".concat(string));
            return;
        }
        c();
        this.q.append((CharSequence) string);
    }

    public final void w() {
        if (this.A != null) {
            int iM = m();
            if (iM == 5) {
                this.q.write(this.x);
            } else if (iM != 3) {
                ds.r("Nesting problem.");
                return;
            }
            i();
            this.t[this.u - 1] = 4;
            r(this.A);
            this.A = null;
        }
    }
}
