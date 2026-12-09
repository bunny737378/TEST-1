package defpackage;

import androidx.glance.appwidget.MyPackageReplacedReceiver;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class md9 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ md9(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 0;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                b3j b3jVar = (b3j) obj;
                b3jVar.getClass();
                return b3jVar.a.b + "_" + b3jVar.b;
            case 1:
                ce9 ce9Var = (ce9) obj;
                ce9Var.getClass();
                return ce9Var.a;
            case 2:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 3:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 4:
                ((l8e) obj).getClass();
                return woiVar;
            case 5:
                ((l8e) obj).getClass();
                return woiVar;
            case 6:
                return ql2.C0(((gj9) obj).c);
            case 7:
                ((l8e) obj).getClass();
                return woiVar;
            case 8:
                rk9 rk9Var = (rk9) obj;
                List listO = bn1.O(qk9.a, qk9.b, ((int) (rk9Var.a.a() >> 32)) < ((int) (rk9Var.b >> 32)) / 2 ? qk9.c : qk9.d);
                w47 w47Var = rk9Var.a;
                long j = rk9Var.b;
                int i2 = (int) (rk9Var.c >> 32);
                eh7 eh7Var = rk9Var.d;
                z2a z2aVar = new z2a(listO.size());
                int size = listO.size();
                while (i < size) {
                    z2aVar.a(((ok9) listO.get(i)).a(w47Var, j, i2, eh7Var));
                    i++;
                }
                return z2aVar;
            case 9:
                rk9 rk9Var2 = (rk9) obj;
                int iA = (int) (rk9Var2.a.a() & 4294967295L);
                long j2 = rk9Var2.b;
                List listO2 = bn1.O(qk9.e, qk9.f, qk9.g, iA < ((int) (j2 & 4294967295L)) / 2 ? qk9.h : qk9.i);
                w47 w47Var2 = rk9Var2.a;
                int i3 = (int) (rk9Var2.c & 4294967295L);
                z2a z2aVar2 = new z2a(listO2.size());
                int size2 = listO2.size();
                while (i < size2) {
                    z2aVar2.a(((pk9) listO2.get(i)).a(w47Var2, j2, i3));
                    i++;
                }
                return z2aVar2;
            case 10:
                ((l8e) obj).getClass();
                return woiVar;
            case 11:
                tp9 tp9Var = (tp9) obj;
                String str = tp9Var.c;
                String str2 = tp9Var.d;
                String str3 = tp9Var.a;
                String str4 = tp9Var.b;
                StringBuilder sbT = tb2.t("SELECT ", str, " AS isMovie, ", str2, " AS id FROM (SELECT * FROM temp.");
                tb2.A(sbT, str3, " EXCEPT SELECT * FROM (", str4, ")) UNION SELECT ");
                tb2.A(sbT, str, ", ", str2, " FROM (SELECT * FROM (");
                return cg5.r(sbT, str4, ") EXCEPT SELECT * FROM temp.", str3, ")");
            case 12:
                return "temp.".concat(((tp9) obj).a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return lra.p("(", ((tp9) obj).b, ")");
            case 14:
                j8e.x((l8e) obj);
                return woiVar;
            case 15:
                hd7[] hd7VarArr = j8e.a;
                ((l8e) obj).b(i8e.z, woiVar);
                return woiVar;
            case 16:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.v0(mn7Var, 5, null, ihk.x, 6);
                return woiVar;
            case 17:
                lf9 lf9Var = (lf9) obj;
                lf9Var.getClass();
                return lf9Var.a.a;
            case 18:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                return qh9Var.a;
            case 19:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                return if9Var.b;
            case 20:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 21:
                ((tk8) obj).getClass();
                return woiVar;
            case 22:
                o3b o3bVar = (o3b) obj;
                return cg5.j(o3bVar.b, o3bVar.c, "[", ", ", ")");
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return cg5.n("  ", ((qpb) entry.getKey()).a, " = ", value instanceof byte[] ? ze0.V0((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            case 24:
                qti qtiVar = (qti) obj;
                qtiVar.getClass();
                return Long.valueOf(qtiVar.a);
            case 25:
                return ((jp2) b5a.c.get(((Integer) obj).intValue())).name();
            case 26:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 27:
                ri7 ri7Var = (ri7) obj;
                int i4 = MyPackageReplacedReceiver.a;
                xi7 xi7Var = (xi7) xi7.m().b();
                ri7Var.d();
                ((ej7) ri7Var.t).B(xi7Var);
                return woiVar;
            case 28:
                return Integer.valueOf((int) (((Integer) obj).intValue() * 0.05f));
            default:
                return Integer.valueOf(-((int) (((Integer) obj).intValue() * 0.05f)));
        }
    }
}
