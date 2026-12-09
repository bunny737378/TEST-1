package defpackage;

import j$.util.DesugarTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xr6 {
    public static final TimeZone a = DesugarTimeZone.getTimeZone("UTC");

    public static void a(StringBuilder sb, int i, int i2) {
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }
}
