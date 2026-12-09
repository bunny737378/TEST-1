package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class qgd {
    public void a(rr5 rr5Var) {
        rr5Var.getClass();
        rr5Var.c();
        try {
            rr5Var.p("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - 86400000) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            rr5Var.w();
        } finally {
            rr5Var.m();
        }
    }
}
