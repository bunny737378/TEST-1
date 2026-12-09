package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b64 extends RuntimeException {
    public final r03 q;

    public b64(r03 r03Var) {
        this.q = r03Var;
        if (r03Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = r03Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            t03 t03Var = (t03) list.get(i);
            if (!ze0.u0(iArr, t03Var.a)) {
                if (t03Var.a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((t03) list.get(i3)).a == 1000) {
                        break;
                    }
                } else {
                    arrayList.add(t03Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", bjb.C(((t03) arrayList.get(i4)).a, "m$"), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        r03 r03Var = this.q;
        if (!r03Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        pw7 pw7VarW = bn1.w();
        List list = r03Var.a;
        list.getClass();
        sdd sddVar = new sdd(list);
        int iB = sddVar.b();
        String str = null;
        String str2 = null;
        for (int i = 0; i < iB; i++) {
            t03 t03Var = (t03) sddVar.get(i);
            zn7 zn7Var = t03Var.b;
            Integer num = t03Var.c;
            if (zn7Var != null) {
                boolean z = zn7Var.a;
                String str3 = (String) zn7Var.b;
                if (str3 == null) {
                    String str4 = z ? "<lambda>" : null;
                    if (str4 != null) {
                        str = str4;
                    } else if (str == null) {
                        str = "<unknown function>";
                    }
                } else {
                    str = str3;
                }
                String str5 = (String) zn7Var.c;
                if (str5 != null) {
                    str2 = str5;
                } else if (str2 == null) {
                    str2 = "<unknown file>";
                }
                List list2 = (List) zn7Var.e;
                String str6 = str + '(' + str2 + ':' + ((num == null || num.intValue() >= list2.size()) ? "<unknown line>" : String.valueOf(((ge8) list2.get(num.intValue())).a)) + ')';
                if (!z) {
                }
                if (!e77.i(str3, "rememberCompositionContext") || !e77.i((String) zn7Var.d, "9igjgp")) {
                    pw7VarW.add(str6);
                }
            }
        }
        pw7 pw7VarN = bn1.n(pw7VarW);
        pw7VarN.getClass();
        sdd sddVar2 = new sdd(pw7VarN);
        int iB2 = sddVar2.b();
        for (int i2 = 0; i2 < iB2; i2++) {
            String str7 = (String) sddVar2.get(i2);
            sb.append("\tat ");
            sb.append(str7);
            sb.append('\n');
        }
        return sb.toString();
    }
}
