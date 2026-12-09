package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class l9g {
    public static final List b;
    public static final l9g c;
    public static final l9g d;
    public static final l9g e;
    public static final l9g f;
    public static final l9g g;
    public static final l9g h;
    public static final l9g i;
    public static final l9g j;
    public final int a;

    static {
        TreeMap treeMap = new TreeMap();
        for (int i2 : lra.F(17)) {
            l9g l9gVar = (l9g) treeMap.put(Integer.valueOf(bvc.d(i2)), new l9g(i2));
            if (l9gVar != null) {
                throw new IllegalStateException("Code value duplication between " + bvc.D(l9gVar.a) + " & " + bvc.D(i2));
            }
        }
        b = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        c = bvc.b(1);
        bvc.b(2);
        d = bvc.b(3);
        e = bvc.b(4);
        bvc.b(5);
        f = bvc.b(6);
        bvc.b(7);
        g = bvc.b(8);
        h = bvc.b(17);
        bvc.b(9);
        i = bvc.b(10);
        bvc.b(11);
        bvc.b(12);
        bvc.b(13);
        bvc.b(14);
        j = bvc.b(15);
        bvc.b(16);
    }

    public l9g(int i2) {
        bvc.q(i2, "canonicalCode");
        this.a = i2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof l9g) && this.a == ((l9g) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        int i2 = this.a;
        return Arrays.hashCode(new Object[]{i2 == 0 ? null : Integer.valueOf(i2 - 1), null});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Status{canonicalCode=");
        switch (this.a) {
            case 1:
                str = "OK";
                break;
            case 2:
                str = "CANCELLED";
                break;
            case 3:
                str = "UNKNOWN";
                break;
            case 4:
                str = "INVALID_ARGUMENT";
                break;
            case 5:
                str = "DEADLINE_EXCEEDED";
                break;
            case 6:
                str = "NOT_FOUND";
                break;
            case 7:
                str = "ALREADY_EXISTS";
                break;
            case 8:
                str = "PERMISSION_DENIED";
                break;
            case 9:
                str = "RESOURCE_EXHAUSTED";
                break;
            case 10:
                str = "FAILED_PRECONDITION";
                break;
            case 11:
                str = "ABORTED";
                break;
            case 12:
                str = "OUT_OF_RANGE";
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                str = "UNIMPLEMENTED";
                break;
            case 14:
                str = "INTERNAL";
                break;
            case 15:
                str = "UNAVAILABLE";
                break;
            case 16:
                str = "DATA_LOSS";
                break;
            case 17:
                str = "UNAUTHENTICATED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", description=null}");
        return sb.toString();
    }
}
