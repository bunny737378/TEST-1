package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class hz3 {
    public final /* synthetic */ byte a;
    public final HashMap b;

    public hz3(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public final List a(String str) {
        List list = (List) this.b.get(str.toLowerCase(Locale.US));
        if (list != null) {
            return list;
        }
        ex6 ex6Var = lx6.t;
        return c2d.v;
    }

    public final String b(String str) {
        Locale locale = Locale.US;
        String lowerCase = str.toLowerCase(locale);
        HashMap map = this.b;
        if (!map.containsKey(lowerCase)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str2 : (List) map.get(str.toLowerCase(locale))) {
            if (str2 != null) {
                if (!z) {
                    sb.append(",");
                }
                sb.append(str2);
                z = false;
            }
        }
        return sb.toString();
    }

    public final void c(String str, String str2) {
        if (str.isEmpty()) {
            vbd.q();
            return;
        }
        str2.getClass();
        String lowerCase = str.toLowerCase(Locale.US);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.b;
        map.put(lowerCase, arrayList);
        ((List) map.get(lowerCase)).add(str2);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList(this.b.entrySet());
                Collections.sort(arrayList, new jt((byte) 2));
                StringBuilder sb = new StringBuilder("{");
                String strValueOf = String.valueOf('=');
                strValueOf.getClass();
                Iterator it = arrayList.iterator();
                try {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        sb.append(cs4.l0(entry.getKey()));
                        sb.append((CharSequence) strValueOf);
                        sb.append(cs4.l0(entry.getValue()));
                        while (it.hasNext()) {
                            sb.append((CharSequence) ", ");
                            Map.Entry entry2 = (Map.Entry) it.next();
                            sb.append(cs4.l0(entry2.getKey()));
                            sb.append((CharSequence) strValueOf);
                            sb.append(cs4.l0(entry2.getValue()));
                        }
                    }
                    sb.append('}');
                    return sb.toString();
                } catch (IOException e) {
                    throw new AssertionError(e);
                }
            default:
                return super.toString();
        }
    }
}
