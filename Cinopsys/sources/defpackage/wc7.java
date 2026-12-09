package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class wc7 extends mb5 {
    public static ArrayList G(p6b p6bVar, boolean z) {
        File file = p6bVar.toFile();
        String[] list = file.list();
        if (list == null) {
            if (z) {
                if (!file.exists()) {
                    qp3.k("no such file: ", p6bVar);
                    return null;
                }
                vbd.t("failed to list ", p6bVar);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(p6bVar.e(str));
        }
        ul2.v0(arrayList);
        return arrayList;
    }

    @Override // defpackage.mb5
    public final void i(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        if (p6bVar.toFile().mkdir()) {
            return;
        }
        pn3 pn3VarY = y(p6bVar);
        if (pn3VarY == null || !pn3VarY.c) {
            vbd.t("failed to create directory: ", p6bVar);
        }
    }

    @Override // defpackage.mb5
    public final List r(p6b p6bVar) {
        ArrayList arrayListG = G(p6bVar, true);
        arrayListG.getClass();
        return arrayListG;
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // defpackage.mb5
    public final List v(p6b p6bVar) {
        return G(p6bVar, false);
    }
}
