package net.cobalt.note.app;

import android.app.job.JobParameters;
import android.app.job.JobService;
import kotlinx.coroutines.internal.C0198d;
import p014h.C0137o;
import p032r0.AbstractC0315e0;
import p032r0.AbstractC0359x;
import p032r0.C0322g1;
import p040w.AbstractC0449r;
import p042z.InterfaceC0459d;

/* JADX INFO: loaded from: classes.dex */
public final class SystemFactory extends JobService {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f594b = 0;

    /* JADX INFO: renamed from: a */
    public final C0198d f595a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), AbstractC0315e0.f707b));

    @Override // android.app.Service
    public final void onDestroy() {
        AbstractC0359x.m398b(this.f595a);
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        jobParameters.getClass();
        AbstractC0359x.m405i(this.f595a, new C0137o(this, jobParameters, (InterfaceC0459d) null, 3), 3);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        jobParameters.getClass();
        return true;
    }
}
