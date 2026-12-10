package com.nikita.pearlcannon;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class CannonState {
    public record StasisEntry(UUID throwerUuid, UUID pearlUuid, ResourceKey<Level> world, Vec3 pos) {
    }

    private final Map<ResourceKey<Level>, Set<BlockPos>> platesByDimension = new HashMap<>();
    private final Map<UUID, StasisEntry> stasisPearlsByUuid = new HashMap<>();

    public void addPlate(ResourceKey<Level> dimension, BlockPos pos) {
        platesByDimension.computeIfAbsent(dimension, k -> new HashSet<>()).add(pos.immutable());
    }

    public boolean removePlate(ResourceKey<Level> dimension, BlockPos pos) {
        Set<BlockPos> set = platesByDimension.get(dimension);
        if (set == null) {
            return false;
        }
        boolean removed = set.remove(pos);
        if (set.isEmpty()) {
            platesByDimension.remove(dimension);
        }
        return removed;
    }

    public boolean hasPlate(ResourceKey<Level> dimension, BlockPos pos) {
        Set<BlockPos> set = platesByDimension.get(dimension);
        return set != null && set.contains(pos);
    }

    public void putStasisPearl(StasisEntry entry) {
        stasisPearlsByUuid.put(entry.pearlUuid(), entry);
    }

    public StasisEntry removeStasisPearl(UUID pearlUuid) {
        return stasisPearlsByUuid.remove(pearlUuid);
    }

    public Map<ResourceKey<Level>, Set<BlockPos>> getPlatesByDimension() {
        return platesByDimension;
    }

    public Map<UUID, StasisEntry> getStasisPearlsByUuid() {
        return stasisPearlsByUuid;
    }
}
