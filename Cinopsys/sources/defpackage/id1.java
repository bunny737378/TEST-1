package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class id1 {
    public static final /* synthetic */ int c = 0;
    public final cd1 a;
    public final Character b;

    static {
        new gd1("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new gd1("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new id1(new cd1("base32()", new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '2', '3', '4', '5', '6', '7'}), '=');
        new id1(new cd1("base32Hex()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V'}), '=');
        new ed1();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public id1(cd1 cd1Var, Character ch) {
        boolean z;
        this.a = cd1Var;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = cd1Var.e;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        if (z) {
            this.b = ch;
        } else {
            ds.i(h6e.p0("Padding character %s was already in alphabet", ch));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof id1)) {
            return false;
        }
        id1 id1Var = (id1) obj;
        return this.a.equals(id1Var.a) && Objects.equals(this.b, id1Var.b);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a.b) + 1237) ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        cd1 cd1Var = this.a;
        sb.append(cd1Var);
        if (8 % cd1Var.c != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }
}
