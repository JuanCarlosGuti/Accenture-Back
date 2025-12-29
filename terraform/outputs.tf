# ==================== OUTPUTS ====================

output "vpc_id" {
  description = "ID de la VPC"
  value       = aws_vpc.main.id
}

output "public_subnet_ids" {
  description = "IDs de las subnets públicas"
  value       = aws_subnet.public[*].id
}

output "private_subnet_ids" {
  description = "IDs de las subnets privadas"
  value       = aws_subnet.private[*].id
}

output "alb_dns_name" {
  description = "DNS name del Application Load Balancer"
  value       = aws_lb.main.dns_name
}

output "alb_url" {
  description = "URL del Application Load Balancer"
  value       = "http://${aws_lb.main.dns_name}"
}

output "ecr_repository_url" {
  description = "URL del repositorio ECR"
  value       = aws_ecr_repository.main.repository_url
}

output "ecs_cluster_name" {
  description = "Nombre del cluster ECS"
  value       = aws_ecs_cluster.main.name
}

output "ecs_service_name" {
  description = "Nombre del servicio ECS"
  value       = aws_ecs_service.main.name
}

output "docdb_endpoint" {
  description = "Endpoint del cluster DocumentDB"
  value       = aws_docdb_cluster.main.endpoint
}

output "docdb_port" {
  description = "Puerto del cluster DocumentDB"
  value       = aws_docdb_cluster.main.port
}

output "cloudwatch_log_group" {
  description = "Nombre del grupo de logs de CloudWatch"
  value       = aws_cloudwatch_log_group.main.name
}

output "swagger_ui_url" {
  description = "URL de Swagger UI"
  value       = "http://${aws_lb.main.dns_name}/swagger-ui.html"
}

output "api_docs_url" {
  description = "URL de la documentación de la API"
  value       = "http://${aws_lb.main.dns_name}/api-docs"
}
