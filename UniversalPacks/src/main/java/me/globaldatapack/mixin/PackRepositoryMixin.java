package me.globaldatapack.mixin;

import java.util.LinkedHashSet;
import java.util.Set;
import me.globaldatapack.GlobalDatapack;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.world.level.validation.DirectoryValidator;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PackRepository.class)
public class PackRepositoryMixin {
    @Shadow @Final @Mutable
    private Set<RepositorySource> sources;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void addGlobalFolder(CallbackInfo ci) {
        // Only touch datapack repositories, not resource pack ones
        if (sources.stream().noneMatch(s -> s instanceof ServerPacksSource)) return;

        Set<RepositorySource> extended = new LinkedHashSet<>(sources);
        extended.add(new FolderRepositorySource(
                GlobalDatapack.folder(),
                PackType.SERVER_DATA,
                PackSource.create(name -> name, true), // true = enabled automatically
                new DirectoryValidator(path -> false)));
        sources = extended;
    }
}
