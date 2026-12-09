package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e66 implements Closeable, Flushable {
    public final sc7 q;

    public e66(sc7 sc7Var) {
        this.q = sc7Var;
        sc7Var.z = 1;
    }

    public final void c(Object obj, boolean z) {
        boolean z2;
        sc7 sc7Var = this.q;
        OutputStreamWriter outputStreamWriter = sc7Var.q;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (mn3.c(obj)) {
            sc7Var.l();
            return;
        }
        if (obj instanceof String) {
            i((String) obj);
            return;
        }
        boolean z3 = false;
        if (obj instanceof Number) {
            if (z) {
                i(obj.toString());
                return;
            }
            if (obj instanceof BigDecimal) {
                sc7Var.v((BigDecimal) obj);
                return;
            }
            if (obj instanceof BigInteger) {
                sc7Var.v((BigInteger) obj);
                return;
            }
            if (obj instanceof Long) {
                long jLongValue = ((Long) obj).longValue();
                sc7Var.w();
                sc7Var.c();
                outputStreamWriter.write(Long.toString(jLongValue));
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Number) obj).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue)) {
                    z3 = true;
                }
                qgl.q(z3);
                sc7Var.w();
                if (sc7Var.z != 1 && (Float.isNaN(fFloatValue) || Float.isInfinite(fFloatValue))) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + fFloatValue);
                }
                sc7Var.c();
                outputStreamWriter.append((CharSequence) Float.toString(fFloatValue));
                return;
            }
            if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                long jIntValue = ((Number) obj).intValue();
                sc7Var.w();
                sc7Var.c();
                outputStreamWriter.write(Long.toString(jIntValue));
                return;
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue)) {
                z3 = true;
            }
            qgl.q(z3);
            sc7Var.w();
            if (sc7Var.z != 1 && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
                throw new IllegalArgumentException("Numeric values must be finite, but was " + dDoubleValue);
            }
            sc7Var.c();
            outputStreamWriter.append((CharSequence) Double.toString(dDoubleValue));
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            sc7Var.w();
            sc7Var.c();
            outputStreamWriter.write(zBooleanValue ? "true" : "false");
            return;
        }
        if (obj instanceof zs3) {
            i(((zs3) obj).c());
            return;
        }
        if (((obj instanceof Iterable) || cls.isArray()) && !(obj instanceof Map) && !(obj instanceof yv5)) {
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
            iArrCopyOf[i2] = 1;
            outputStreamWriter.write(91);
            Iterator it = qsh.v(obj).iterator();
            while (it.hasNext()) {
                c(it.next(), z);
            }
            sc7Var.g(']', 1, 2);
            return;
        }
        if (cls.isEnum()) {
            String str = pa5.b((Enum) obj).d;
            if (str == null) {
                sc7Var.l();
                return;
            } else {
                i(str);
                return;
            }
        }
        sc7Var.w();
        sc7Var.c();
        int i3 = sc7Var.u;
        int[] iArrCopyOf2 = sc7Var.t;
        if (i3 == iArrCopyOf2.length) {
            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3 << 1);
            sc7Var.t = iArrCopyOf2;
        }
        int i4 = sc7Var.u;
        sc7Var.u = i4 + 1;
        iArrCopyOf2[i4] = 3;
        sc7Var.q.write(123);
        boolean z4 = (obj instanceof Map) && !(obj instanceof yv5);
        jg2 jg2VarB = z4 ? null : jg2.b(cls, false);
        for (Map.Entry entry : mn3.e(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String str2 = (String) entry.getKey();
                if (z4) {
                    z2 = z;
                } else {
                    pa5 pa5VarA = jg2VarB.a(str2);
                    Field field = pa5VarA == null ? null : pa5VarA.b;
                    z2 = (field == null || field.getAnnotation(fc7.class) == null) ? false : true;
                }
                g(str2);
                c(value, z2);
            }
        }
        sc7Var.g('}', 3, 5);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.q.flush();
    }

    public final void g(String str) {
        Objects.requireNonNull(str, "name == null");
        sc7 sc7Var = this.q;
        if (sc7Var.A != null) {
            ds.r("Already wrote a name, expecting a value.");
            return;
        }
        int iM = sc7Var.m();
        if (iM == 3 || iM == 5) {
            sc7Var.A = str;
        } else {
            ds.r("Please begin an object before writing a name.");
        }
    }

    public final void i(String str) throws IOException {
        sc7 sc7Var = this.q;
        if (str == null) {
            sc7Var.l();
            return;
        }
        sc7Var.w();
        sc7Var.c();
        sc7Var.r(str);
    }
}
