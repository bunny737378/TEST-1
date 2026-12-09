package defpackage;

import android.text.TextUtils;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ufl implements Closeable {
    public final ufl q = null;
    public final UUID t;
    public final String u;
    public final String v;
    public Thread w;

    public ufl(String str, UUID uuid, String str2, mgl mglVar) {
        this.v = str;
        this.t = uuid;
        this.u = str2;
        mglVar.getClass();
        this.w = Thread.currentThread();
    }

    public static String c(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        mgl mglVarC = agl.c();
        ufl uflVar = mglVarC.b;
        String str = this.v;
        if (uflVar == null) {
            throw new uh2(bjb.t(new StringBuilder(str.length() + 101), "Tried to end [", str, "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."), (byte) 9);
        }
        if (this == uflVar) {
            agl.b(mglVarC, uflVar.q);
            this.w = null;
            return;
        }
        String str2 = uflVar.v;
        StringBuilder sb = new StringBuilder(str.length() + 79 + str2.length() + 1);
        tb2.A(sb, "Tried to end span ", str, ", but that span is not the current span. The current span is ", str2);
        sb.append('.');
        throw new uh2(sb.toString(), (byte) 10);
    }

    public hgl g() {
        return ggl.e;
    }

    public final String toString() {
        AtomicReference atomicReference = agl.a;
        ufl uflVar = this;
        int i = 0;
        int length = 0;
        while (uflVar != null) {
            i++;
            length += uflVar.v.length();
            uflVar = uflVar.q;
            if (uflVar != null) {
                length += 4;
            }
        }
        if (i > 250) {
            String[] strArr = new String[i];
            ufl uflVar2 = this;
            for (int i2 = i - 1; i2 >= 0; i2--) {
                strArr[i2] = uflVar2.v;
                uflVar2 = uflVar2.q;
            }
            px6 px6Var = new px6(4);
            npi it = (i != 0 ? i != 1 ? rx6.o(i, (Object[]) strArr.clone()) : new qsf(strArr[0]) : j2d.B).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                px6Var.g(it.next(), Integer.valueOf(i3));
                i3++;
            }
            i2d i2dVarB = px6Var.b(true);
            int i4 = i2dVarB.v;
            int i5 = i >> 2;
            kgl kglVar = null;
            if (i4 <= i5) {
                int[] iArr = new int[i + 1];
                for (int i6 = 0; i6 < i; i6++) {
                    iArr[i6] = ((Integer) i2dVarB.get(strArr[i6])).intValue();
                }
                iArr[i] = i4;
                kgl kglVarD = lgl.a(iArr).d();
                if ((kglVarD.b - kglVarD.a) * kglVarD.c >= i5) {
                    kglVar = kglVarD;
                }
            }
            String strConcat = "";
            if (kglVar != null) {
                int i7 = kglVar.a;
                String strConcat2 = i7 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i7))).concat(" -> ") : "";
                int i8 = kglVar.b;
                int i9 = kglVar.c;
                int i10 = ((i8 - i7) * i9) + i7;
                strConcat = i10 < i ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i10, i)))) : "";
                String strJoin = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i7, i8));
                Locale locale = Locale.US;
                strConcat = strConcat2 + "{" + strJoin + "}x" + i9 + strConcat;
            }
            if (!strConcat.isEmpty()) {
                return strConcat;
            }
        }
        char[] cArr = new char[length];
        while (this != null) {
            String str = this.v;
            length -= str.length();
            str.getChars(0, str.length(), cArr, length);
            this = this.q;
            if (this != null) {
                length -= 4;
                " -> ".getChars(0, 4, cArr, length);
            }
        }
        return new String(cArr);
    }
}
