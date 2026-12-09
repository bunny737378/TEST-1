package defpackage;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zp6 {
    public String a;
    public String b;
    public final int c;

    public zp6(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.b = string;
        this.a = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (!(length <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i = 2;
        while (i <= 7 && !Log.isLoggable(this.a, i)) {
            i++;
        }
        this.c = i;
    }

    public zp6(int i, String str, fo6 fo6Var) {
        qgl.q(i >= 0);
        this.c = i;
        fo6Var.getClass();
    }

    public zp6(wp6 wp6Var) {
        this(wp6Var.f, wp6Var.g, wp6Var.h.c);
        try {
            String strH = wp6Var.h();
            this.a = strH;
            if (strH.length() == 0) {
                this.a = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
        StringBuilder sbA = aq6.a(wp6Var);
        if (this.a != null) {
            sbA.append(rcg.a);
            sbA.append(this.a);
        }
        this.b = sbA.toString();
    }
}
