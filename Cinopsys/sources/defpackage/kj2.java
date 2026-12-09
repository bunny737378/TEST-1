package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class kj2 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public kj2(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException, byte b) {
        switch (b) {
            case 6:
                Locale locale = Locale.US;
                StringBuilder sbU = bjb.u(j, "Pos: ", ", limit: ");
                sbU.append(j2);
                sbU.append(", len: ");
                sbU.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbU.toString()), indexOutOfBoundsException);
                break;
            default:
                Locale locale2 = Locale.US;
                StringBuilder sbU2 = bjb.u(j, "Pos: ", ", limit: ");
                sbU2.append(j2);
                sbU2.append(", len: ");
                sbU2.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbU2.toString()), indexOutOfBoundsException);
                break;
        }
    }

    public /* synthetic */ kj2(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public kj2(int i, int i2, int i3, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbU = bjb.u(i, "Pos: ", ", limit: ");
        sbU.append(i2);
        sbU.append(", len: ");
        sbU.append(i3);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbU.toString()), indexOutOfBoundsException);
    }

    public kj2(String str, IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
    }
}
