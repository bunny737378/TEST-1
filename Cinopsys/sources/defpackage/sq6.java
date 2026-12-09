package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class sq6 {
    public static final u47 a = new u47(500, 599, 1);

    public static final Throwable a(Exception exc) {
        String message;
        return ((exc instanceof IllegalStateException) && (message = exc.getMessage()) != null && edg.E0(message, "Content-Length mismatch", false)) ? new IOException(exc.getMessage(), exc) : exc;
    }

    public static final x1d b(String str, String str2, long j, k3b... k3bVarArr) {
        List listN = bn1.N(new k3b("Retry-After", String.valueOf(j)));
        ArrayList arrayList = new ArrayList(listN.size() + k3bVarArr.length);
        arrayList.addAll(listN);
        List listAsList = Arrays.asList(k3bVarArr);
        listAsList.getClass();
        arrayList.addAll(listAsList);
        return new x1d(str, str2, arrayList);
    }

    public static final String c(qa6 qa6Var, String str) {
        qa6Var.getClass();
        List listD = qa6Var.d(str);
        if (listD != null) {
            return (String) ql2.T0(listD);
        }
        return null;
    }
}
