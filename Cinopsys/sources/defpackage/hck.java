package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hck extends fu5 implements yt5 {
    public static final hck z = new hck(6, ick.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        n33 n33Var = (n33) obj2;
        pck pckVar = (pck) obj3;
        WorkDatabase workDatabase = (WorkDatabase) obj4;
        frh frhVar = (frh) obj5;
        ssb ssbVar = (ssb) obj6;
        context.getClass();
        n33Var.getClass();
        pckVar.getClass();
        workDatabase.getClass();
        frhVar.getClass();
        pw7 pw7VarW = bn1.w();
        String str = pod.a;
        svg svgVar = new svg(context, workDatabase, n33Var);
        String str2 = f1b.a;
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        f1b.a(packageManager, new ComponentName(context, (Class<?>) SystemJobService.class), true, e1b.z);
        df8.e().a(pod.a, "Created SystemJobScheduler and enabled SystemJobService");
        pw7VarW.add(svgVar);
        pw7VarW.add(new t56(context, n33Var, frhVar, ssbVar, new y9e(ssbVar, pckVar), pckVar));
        return bn1.n(pw7VarW);
    }
}
