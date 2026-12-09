package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class arj implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ arj(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        int iJ;
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                nsh.n(kadVar, str);
                return woiVar;
            case 1:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                nsh.n(kadVar2, str);
                return woiVar;
            case 2:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                nsh.n(kadVar3, str);
                return woiVar;
            case 3:
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                nsh.n(kadVar4, str);
                return woiVar;
            case 4:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.e("user", "filter_type", false);
                kadVar5.e(str, "q", false);
                kadVar5.e(20, "limit", false);
                return woiVar;
            case 5:
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("SELECT name FROM workname WHERE work_spec_id=?");
                try {
                    jjdVarF0.A(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 6:
                bjd bjdVar2 = (bjd) obj;
                bjdVar2.getClass();
                jjd jjdVarF1 = bjdVar2.f0("UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.Z();
                    iJ = zsk.J(bjdVar2);
                } finally {
                    jjdVarF1.close();
                }
                break;
            case 7:
                bjd bjdVar3 = (bjd) obj;
                bjdVar3.getClass();
                jjd jjdVarF2 = bjdVar3.f0("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.Z();
                    iJ = zsk.J(bjdVar3);
                } finally {
                    jjdVarF2.close();
                }
                break;
            default:
                bjd bjdVar4 = (bjd) obj;
                bjdVar4.getClass();
                jjd jjdVarF3 = bjdVar4.f0("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                try {
                    jjdVarF3.A(1, str);
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
        }
        return Integer.valueOf(iJ);
    }
}
